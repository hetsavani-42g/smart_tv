package com.gears42.printertest;

import java.io.DataInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.rmi.RMISecurityManager;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.json.JSONObject;

import com.hivemq.client.mqtt.mqtt5.Mqtt5Client;
import com.hivemq.client.mqtt.mqtt5.Mqtt5ClientBuilder;
import com.hivemq.client.mqtt.mqtt5.lifecycle.Mqtt5ClientConnectedContext;
import com.hivemq.client.mqtt.mqtt5.lifecycle.Mqtt5ClientDisconnectedContext;
import com.hivemq.client.util.TypeSwitch;
import com.zebra.sdk.printer.PrinterAlert;
import com.zebra.sdk.printer.ZebraPrinterFactory;
import com.zebra.sdk.printer.ZebraPrinterLinkOs;
import com.zebra.sdk.remote.comm.AlertMonitorI;
import com.zebra.sdk.remote.comm.RemoteConnection;
import com.zebra.sdk.settings.AlertCondition;
import com.zebra.sdk.settings.AlertDestination;
import com.zebra.sdk.settings.internal.AlertsUtilLinkOs;

import java.util.*;

public class MQTTManager {

	final static String toDeviceTopic = "CONNECTORTODEVICE/";
	static ExecutorService executor = Executors.newFixedThreadPool(Settings.getThredPollCount());
	static ExecutorService gatewayDisableExecutor = Executors.newFixedThreadPool(Settings.getThredPollCount());

//	public static HashMap<String, Mqtt5Client> clients = new HashMap<>();
	public static Mqtt5Client client;
	

	public static void createMqttClient(String thingId, String customerId, String password) {
		try {
			
				Mqtt5ClientBuilder builder = Mqtt5Client.builder()
						.identifier(thingId.toLowerCase() + "," + customerId)
						.serverHost(Settings.getBrokerURL())
						.serverPort(Settings.getBrokerPort())
						.addDisconnectedListener(context -> {
							TypeSwitch.when(context).is(Mqtt5ClientDisconnectedContext.class, context5 -> {
								disconnectCallback(context5, thingId, customerId, password);
							});
						});

				if (Settings.isTLSEnable()) {
					client = builder.sslWithDefaultConfig().build();
				} else {
					client = builder.build();
				}

				client.toBlocking().connectWith().simpleAuth().username(customerId).password(password.getBytes())
						.applySimpleAuth().cleanStart(false).send();
			
				subscribe(thingId, customerId);
				
				

			
		} catch (Exception ex) {
			System.out.println(ex);
		}
	}

	private static void disconnectCallback(Mqtt5ClientDisconnectedContext context5, String thingId,String customerId, String password) {
		try {

				context5.getReconnector()
					.connectWith()
					.simpleAuth()
					.username(customerId).password(password.getBytes())
					.applySimpleAuth()
					.applyConnect()
					.reconnect(true)
					.delay(10, TimeUnit.SECONDS);
			
				System.out.println("reconnecting...");
			
		} catch (Exception e) {
			System.out.println(e);
		}
		
	}

	public static void subscribe(String thingId, String customerId) {
		try {
			
			client.toAsync().subscribeWith()
					.topicFilter(Constants.CONNECTORTODEVICE + thingId + "/" + customerId).callback(publish -> {
						
						String message = new String(publish.getPayloadAsBytes(), StandardCharsets.UTF_8);
						System.out.println("Received message on topic " + publish.getTopic() + ": " + message);
						
						executor.submit(() -> {
							
							try {
//								MessageProcessor.processMessage(message, thingId, customerId);
								
							} catch (Exception ex) {
								System.out.println(ex);
							}
						});

					}).send();
			
			client.toAsync().subscribeWith()
					.topicFilter(Constants.GATEWAY_DISABLED_TOPIC + "/" + customerId).callback(publish -> {
						
						String message = new String(publish.getPayloadAsBytes(), StandardCharsets.UTF_8);
						System.out.println("Received message on topic " + publish.getTopic() + ": " + message);
						
						gatewayDisableExecutor.submit(() -> {
														
							disconnect(Utility.getCombineThingIDCustomerID(thingId, customerId),client);
						});
						
					}).send();
			
			System.out.println("Started subscribing on " + Constants.CONNECTORTODEVICE + thingId + "/" + customerId);
			
		} catch (Exception ex) {
			System.out.println(ex);
		}
	}

	public static void publish(String thingId, String payload, String customerId) {
		try {
			
			client.toBlocking().publishWith()
					.topic(Constants.DEVICETOCONNECTOR).payload(payload.getBytes()).send();
			System.out.println("Payload sent for :" + thingId + "/" + customerId);
			System.out.println("Payload :" + payload);
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void disconnect(String thingIdCustomerId,Mqtt5Client client) {
		try {
			
			System.out.println("disconnecting..");
			if (client != null) {
				client.toBlocking().disconnect();
				client = null;
			}
			System.out.println("disconnectted..");
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}


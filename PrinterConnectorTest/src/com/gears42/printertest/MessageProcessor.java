package com.gears42.printertest;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.Provider.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

import org.apache.commons.io.FilenameUtils;
import org.json.JSONObject;

import com.zebra.sdk.printer.SGD;
import com.zebra.sdk.printer.ZebraPrinterFactory;
import com.zebra.sdk.printer.ZebraPrinterLinkOs;
import com.zebra.sdk.remote.comm.RemoteConnection;

public class MessageProcessor {

	public static List<String> firmwareUpgradeThreadList = new ArrayList<String>();
	public static HashMap<String,Long> DeviceUpdateInterval = new  HashMap<String,Long>();

	public static void processMessage(String message, String thingId, String customerId) {
		try {

			if (Utility.validateData(message)) {

				JSONObject messageJson = new JSONObject(message);
				String subTopic = messageJson.getString(Constants.SUBTOPIC);
				JSONObject data = messageJson.getJSONObject(Constants.DATA);


				switch (subTopic) {

					case Constants.UPDATE:	
						updateProperties(data, thingId, customerId);		
						break;

					case Constants.PROPERTYJOB:
						processPropertyJob(data, thingId, customerId);
						break;

					case Constants.ACTIONJOB:
						processActionJob(data, thingId, customerId);							
						break;

					case Constants.DELETE_DEVICE:
						processDeleteDevice(data, customerId);
						break;

					case Constants.SECRET_PASSWORD:
						processSecretPassword(data, thingId, customerId);
					break;

					case Constants.REGISTRATION_FAILED:
						processRegistrationFailed(data);
						break;
					
					case Constants.NAME_CHANGE:
						changePrinterName(data,thingId,customerId);
						break;

					case Constants.TROUBLESHOOT_JOB:
						processTroubleShootJob(data, thingId, customerId);
						break;

					case Constants.GET_S3_UPLOAD_URL_RESPONSE:
						processGetS3UploadURLResponse(data,thingId,customerId);
						break;
				}
				
			} else {
				System.out.println("Invalid message");
			}

		} catch (Exception e) {
			System.out.println(e);
		}

	}

	private static void updateProperties(JSONObject data, String thingId, String customerId) {
		String jobDetails = "";
		boolean isSuccess = false;
		boolean isComplianceUpdater = false;
		JSONObject payload = new JSONObject();
		JSONObject propertiesValue = new JSONObject();
		PrinterModel model = null;
		
		try {
			if (data.has(Constants.JOBDETAILS)) {
				jobDetails = data.getString(Constants.JOBDETAILS);
			}

			if(jobDetails.contains(Constants.COMPLIANCE_UPDATE) ) {
				isComplianceUpdater = true;
			}
			
			System.out.println("Processing Update");
			model = Utility.printerModel;
			if (model != null && !Utility.isNullOrEmpty(thingId)) {

				if (!Utility.isNullOrEmpty(model.getBluetoothFriendlyName())) {
					propertiesValue.put(Constants.BLUETOOTH_NAME, model.getBluetoothFriendlyName());
				}

				propertiesValue.put(Constants.TIMEDOUT_FOR_READ, model.getMaxTimeoutForRead());
				propertiesValue.put(Constants.MAX_DATA_TO_WRITE, model.getMaxDataToWrite());
				propertiesValue.put(Constants.TIME_WAIT_FOR_DATA, model.getMapTimeToWaitForMoreData());

				if (!Utility.isNullOrEmpty(model.getHeadStatus())) {
					propertiesValue.put(Constants.PRINTER_HEAD_STATUS, model.getHeadStatus());
				}

				if (!Utility.isNullOrEmpty(model.getPaperStatus())) {
					propertiesValue.put(Constants.PAPER_OUT, model.getPaperStatus());
				}

				if (!Utility.isNullOrEmpty(model.getRibbonStatus())) {
					propertiesValue.put(Constants.RIBBON_OUT_STATUS, model.getRibbonStatus());
				}

				if (!Utility.isNullOrEmpty(model.getPrintSpeed())) {
					propertiesValue.put(Constants.PRINT_SPEED, model.getPrintSpeed());
				}

				if (!Utility.isNullOrEmpty(model.getBatteryPercentage())) {
					propertiesValue.put(Constants.BATTERY, model.getBatteryPercentage());
				}

				if (!Utility.isNullOrEmpty(model.getDeviceUptime())) {
					propertiesValue.put(Constants.DEVICE_UPTIME, model.getDeviceUptime());
				}

				if (!Utility.isNullOrEmpty(model.getTotalJobs())) {
					propertiesValue.put(Constants.TOTAL_JOBS_APPLIED, model.getTotalJobs());
				}

				if (!Utility.isNullOrEmpty(model.getAvailablePhysicalMemory())) {
					propertiesValue.put(Constants.AVAILABLE_PHYSICAL_MEMORY, model.getAvailablePhysicalMemory());
				}

				if (!Utility.isNullOrEmpty(model.getTotalPhysicalMemory())) {
					propertiesValue.put(Constants.TOTAL_PHYSICAL_MEMORY, model.getTotalPhysicalMemory());
				}

				if (!Utility.isNullOrEmpty(model.getAvailableStorageMemory())) {
					propertiesValue.put(Constants.AVAILABLE_STORAGE_MEMORY, model.getAvailableStorageMemory());
				}

				if (!Utility.isNullOrEmpty(model.getTotalStorageMemory())) {
					propertiesValue.put(Constants.TOTAL_STORAGE_MEMORY, model.getTotalStorageMemory());
				}

				if (!Utility.isNullOrEmpty(model.getModelName())) {
					propertiesValue.put(Constants.MODEL_NAME, model.getModelName());
				}

				if (!Utility.isNullOrEmpty(model.getBatterySerial())) {
					propertiesValue.put(Constants.BATTERY_SERIAL, model.getBatterySerial());
				}

				if (!Utility.isNullOrEmpty(model.getFirmwareVersion())) {
					propertiesValue.put(Constants.FIRMWARE_VERSION, model.getFirmwareVersion());
				}

				if (!Utility.isNullOrEmpty(model.getMacAddress())) {
					propertiesValue.put(Constants.MAC_ADDRESS, model.getMacAddress());
				}

				if (!Utility.isNullOrEmpty(model.getConnectionType())) {
					propertiesValue.put(Constants.INTERFACE_TYPE, model.getConnectionType());
				}

				propertiesValue.put(Constants.LAST_ALERT, "N/A" );

				if (!Utility.isNullOrEmpty(model.getIPAddress())) {
					propertiesValue.put(Constants.IP_ADDRESS, model.getIPAddress());
				}

				String deviceTime = Utility.getDeviceTime();
				if (!Utility.isNullOrEmpty(deviceTime)) {
					propertiesValue.put(Constants.DEVICE_DATE_TIME, deviceTime);
				}

				if (!Utility.isNullOrEmpty(model.getIsLogsEnabled())) {
					propertiesValue.put(Constants.LOGS_ENABLED, model.getIsLogsEnabled());
				}

				if (!Utility.isNullOrEmpty(model.getErrorPacketsReceived())) {
					propertiesValue.put(Constants.ERROR_PACKETS_RECEIVED, model.getErrorPacketsReceived());
				}

				if (!Utility.isNullOrEmpty(model.getTotalPacketsReceived())) {
					propertiesValue.put(Constants.TOTAL_PACKETS_RECEIVED, model.getTotalPacketsReceived());
				}

				if (!Utility.isNullOrEmpty(model.getErrorPacketsSent())) {
					propertiesValue.put(Constants.ERROR_PACKETS_SENT, model.getErrorPacketsSent());
				}

				if (!Utility.isNullOrEmpty(model.getTotalPacketsSent())) {
					propertiesValue.put(Constants.TOTAL_PACKETS_SENT, model.getTotalPacketsSent());
				}

				if (!Utility.isNullOrEmpty(model.getNetworkSpeed())) {
					propertiesValue.put(Constants.NETWORK_SPEED, model.getNetworkSpeed());
				}

				if (!Utility.isNullOrEmpty(model.getTransmissionRate())) {
					propertiesValue.put(Constants.TRANSMISSION_RATE, model.getTransmissionRate());
				}

				if (!Utility.isNullOrEmpty(model.getSignalStrength())) {
					propertiesValue.put(Constants.SIGNAL_STRENGTH, model.getSignalStrength());
				}
				
				isSuccess = true;
				
			} else {
				System.out.println("no things in available with thingID " + thingId);
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}

		try {
			
			final boolean success = isSuccess;
			final String jobDetail = jobDetails;
			payload.put(Constants.SUBTOPIC, Constants.UPDATERESPONSE);
			payload.put(Constants.DATA, new JSONObject() {
				{
					put(Constants.THING_ID, thingId);
					put(Constants.PROPERTIES, propertiesValue);
					put(Constants.IS_SUCCESS, success);
					put(Constants.JOBDETAILS, jobDetail);
				}
			});
			
			MQTTManager.publish(thingId, payload.toString(), customerId);
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	private static void processPropertyJob(JSONObject data, String thingId, String customerId) {
		boolean result = true;
		try {

			System.out.println("Processing Property Job " + data.toString());
			
			if (data.has(Constants.PROPERTY_PAYLOAD)) {

				JSONObject propertyPaylad = data.getJSONObject(Constants.PROPERTY_PAYLOAD);
				Iterator<String> iterator = propertyPaylad.keys();

				while (iterator.hasNext()) {

					String propertyName = iterator.next();
					
					if(Utility.isNullOrEmpty(propertyPaylad.getString(propertyName))) {
						
						result = false;
					} else if (result && propertyName.equalsIgnoreCase(Utility.formatName(Constants.BLUETOOTH_NAME))) {
						result = updateBluetoothName(propertyPaylad.getString(propertyName), thingId, customerId);


					} else if (result && propertyName.equalsIgnoreCase(Utility.formatName(Constants.TIME_WAIT_FOR_DATA))) {
						result = updateTimeToWaitForMoreData(propertyPaylad.getInt(propertyName), thingId, customerId);


					} else if (result && propertyName.equalsIgnoreCase(Utility.formatName(Constants.TIMEDOUT_FOR_READ))) {
						result = updateMaxTimeoutForRead(propertyPaylad.getInt(propertyName), thingId, customerId);


					} else if (result && propertyName.equalsIgnoreCase(Utility.formatName(Constants.MAX_DATA_TO_WRITE))) {
						result = updateMaxDataToWrite(propertyPaylad.getInt(propertyName), thingId, customerId);
						
					}
				}
				
			}
			
		} catch (Exception e) {
			System.out.println(e);
			result = false;
		}

		try {
			
			JSONObject payload = new JSONObject();
			payload.put(Constants.SUBTOPIC, Constants.PROPERTYJOBRESPONSE);
			data.put(Constants.IS_SUCCESS, result);
			payload.put(Constants.DATA, data);
			
			MQTTManager.publish(thingId, payload.toString(), customerId);
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	private static boolean updateBluetoothName(String name, String thingId, String customerId) {
		try {
			
			System.out.println("trying to edit bluetooth name of device:" + name);
			Utility.printerModel.setBluetoothFriendlyName(name);
			return true;

		} catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}

	private static boolean updateTimeToWaitForMoreData(int time, String thingId, String customerId) {
		try {
			
			System.out.println("trying to edit time to wait for more data:" + time);
			Utility.printerModel.setMapTimeToWaitForMoreData(time);
			return true;
		} catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}

	private static boolean updateMaxTimeoutForRead(int time, String thingId, String customerId) {
		try {
			
			System.out.println("trying to edit max timeout for read:" + time);
			Utility.printerModel.setMaxTimeoutForRead(time);
			return true;
		} catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}

	private static boolean updateMaxDataToWrite(int data, String thingId, String customerId) {
		try {
			
			System.out.println("trying to edit max data for write:" + data);
			Utility.printerModel.setMaxDataToWrite(data);
			return true;
		} catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}

	public static void processActionJob(JSONObject data, String thingId, String customerId) {
		try {
			
			System.out.println("Processing Action Job: " + data.toString());
			boolean result = true;


			JSONObject payload = new JSONObject();
			payload.put(Constants.SUBTOPIC, Constants.ACATIONJOBRESPONSE);

			data.put(Constants.IS_SUCCESS, result);

			payload.put(Constants.DATA, data);

			MQTTManager.publish(thingId, payload.toString(), customerId);
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	private static void processDeleteDevice(JSONObject data, String customerId) {
		try {
			
			System.out.println("Processing device deletion " + data.toString());
			
			if (data.has(Constants.THING_ID) && !Utility.isNullOrEmpty(data.getString(Constants.THING_ID))) {

				String thingId = data.getString(Constants.THING_ID);
				
				JSONObject payload = new JSONObject();
				
				payload.put(Constants.SUBTOPIC, Constants.DELETE_DEVICE_RESPONSE);

				JSONObject responseData = new JSONObject();
				responseData.put(Constants.THING_ID, thingId);
				responseData.put(Constants.CUSTOMERID, customerId);

				payload.put(Constants.DATA, responseData);

				MQTTManager.publish(thingId, payload.toString(), customerId);

				Application.keepRunning = false;
					System.out.println(thingId + " successfully deleted");
			
				
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	private static void processRegistrationFailed(JSONObject data) {
		try {
			
			if (data.has(Constants.THING_ID) && data.has(Constants.REASON) && !Utility.isNullOrEmpty(data.getString(Constants.REASON))) {
				System.out.println("Registration failed " + data.getString(Constants.REASON));
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	private static void processSecretPassword(JSONObject data, String thingId, String customerId) {
		try {
			
			if (data.has(Constants.THING_ID) && data.has(Constants.SECRET_PASSWORD) && !Utility.isNullOrEmpty(data.getString(Constants.SECRET_PASSWORD))) {
				
				System.out.println("secret password is : " + data.getString(Constants.SECRET_PASSWORD));
				String hiddenPass = data.getString(Constants.SECRET_PASSWORD).trim();
				
				System.out.println("Hidden password : " + hiddenPass);
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	private static void changePrinterName(JSONObject data, String thingId, String customerId) {
		try {
			if (data.has(Constants.THING_ID) && data.has(Constants.NAME_CHANGE_JOB_PAYLOAD)) {
				
				JSONObject nameChangePayload = data.getJSONObject(Constants.NAME_CHANGE_JOB_PAYLOAD);
				if(nameChangePayload.has(Constants.DEVICE_NAME) && !Utility.isNullOrEmpty(nameChangePayload.getString(Constants.DEVICE_NAME))) {
					String deviceName = nameChangePayload.getString(Constants.DEVICE_NAME).trim();
					System.out.println("Device Name changed to "+deviceName + " for :"+thingId);
					Utility.printerModel.setName(deviceName);
					data.put(Constants.IS_SUCCESS, true);
					
					JSONObject payload = new JSONObject();
					payload.put(Constants.SUBTOPIC, Constants.NAME_CHANGE_RESPONSE);
					payload.put(Constants.DATA, data);
					
					MQTTManager.publish(thingId, payload.toString(), customerId);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	private static void processTroubleShootJob(JSONObject data, String thingId, String customerId) {
		try {
			if (data.has(Constants.THING_ID) && data.has(Constants.TROUBLESHOOT_PAYLOAD)) {
				
				JSONObject troubleShootPayLoad = data.getJSONObject(Constants.TROUBLESHOOT_PAYLOAD);
				if(troubleShootPayLoad.has(Constants.S3_PATH)) {

					JSONObject payload = new JSONObject();
					payload.put(Constants.SUBTOPIC, Constants.GET_S3_UPLOAD_URL);
					String jobDetails = data.getString(Constants.JOB_DETAILS);

					JSONObject responseData = new JSONObject();
					responseData.put(Constants.THING_ID, thingId);
					responseData.put(Constants.CUSTOMERID, customerId);
					responseData.put(Constants.S3_BASE_URL,troubleShootPayLoad.getString(Constants.S3_PATH));
					responseData.put(Constants.FILE_SIZE,troubleShootPayLoad.has(Constants.PASSWORD_KEY) ? 123 : 123456 );
					responseData.put(Constants.JOB_DETAILS,jobDetails);
					if(troubleShootPayLoad.has((Constants.PASSWORD_KEY))) {
						responseData.put(Constants.PASSWORD_KEY,troubleShootPayLoad.getString((Constants.PASSWORD_KEY)));
					}

					payload.put(Constants.DATA, responseData);
					
					MQTTManager.publish(thingId, payload.toString(), customerId);
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	private static void processGetS3UploadURLResponse(JSONObject data, String thingId, String customerId) {
		try {
			
			System.out.println("Processing Action Job: " + data.toString());
			boolean result = true;

			String uploadURL = data.getString(Constants.UPLOAD_URL);
			if(!Utility.isNullOrEmpty(uploadURL) && uploadURL.contains("PRINTER_ALLCV")) {
				String password = data.optString(Constants.PASSWORD_KEY);
				result = Utility.uploadPrinterAllCVToS3(thingId, customerId, uploadURL, password);
			}
			Utility.uploadToS3(thingId, customerId, uploadURL);
			JSONObject payload = new JSONObject();
			payload.put(Constants.SUBTOPIC, Constants.UPLOAD_LOGS_RESPONSE);

			data.put(Constants.IS_SUCCESS, result);

			payload.put(Constants.DATA, data);

			MQTTManager.publish(thingId, payload.toString(), customerId);
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}

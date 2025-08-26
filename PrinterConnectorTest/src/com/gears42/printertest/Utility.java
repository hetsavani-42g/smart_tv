package com.gears42.printertest;


import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.Provider.Service;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;

import com.hivemq.client.mqtt.mqtt5.Mqtt5Client;
import com.zebra.sdk.printer.SGD;
import com.zebra.sdk.remote.comm.RemoteConnection;
import com.zebra.sdk.settings.internal.AlertsUtilLinkOs;

import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

public class Utility {
	public static PrinterModel printerModel;
	public static TVModel tvModel;

	public static boolean isNullOrEmpty(String strValue) {
		if (strValue == null || strValue.equals("") || strValue.trim().length() == 0
				|| strValue.trim().equalsIgnoreCase("?")) {
			return true;
		} else {
			return false;
		}
	}
	
	public static String getBase64(String value){
        try {
        	return Base64.getEncoder().encodeToString(value.getBytes("UTF-8")).replace("\n","");
        }catch (Exception e){
        	System.out.println(e);
        }
        return "";
    }
	
	public static String getSHA512(String value){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] digest = md.digest(value.getBytes());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < digest.length; i++) {
                sb.append(Integer.toString((digest[i] & 0xff) + 0x100, 16).substring(1));
            }
            return new String(sb);
        }catch (Exception e){
        	System.out.println(e);
        }
        return "";
    }

	public static boolean validateData(String message) {
		try {
			
			if (Utility.isNullOrEmpty(message)) {
				System.out.println("Message empty");
				return false;
			}

			JSONObject messageJson = null;
			
			try {
				messageJson = new JSONObject(message);
			} catch (JSONException e) {
				System.out.println(e);
				System.out.println("Message should be JSONObject");
				return false;
			}

			if (!messageJson.has(Constants.SUBTOPIC) || Utility.isNullOrEmpty(messageJson.getString(Constants.SUBTOPIC))) {
				System.out.println("'subTopic' missing");
				return false;
			}

			if (!messageJson.has(Constants.DATA)
					|| Utility.isNullOrEmpty(messageJson.getJSONObject(Constants.DATA).toString())
					|| !(messageJson.getJSONObject(Constants.DATA).length() > 0)) {
				System.out.println("'data' missing");
				return false;
			}

			String subTopic = messageJson.getString(Constants.SUBTOPIC);
			JSONObject data = null;
			
			try {
				
				data = messageJson.getJSONObject(Constants.DATA);
				System.out.println(data.toString());

			} catch (Exception e) {
				System.out.println(e);
				System.out.println("data should be JSONObject");
				return false;
			}

			if (subTopic.equals(Constants.PROPERTYJOB)) {
				
				if (!data.has(Constants.PROPERTY_PAYLOAD)) {
					System.out.println("'propertyPayload' missing");
					return false;
				}
				
				if (!data.has(Constants.JOBDETAILS)) {
					System.out.println("'jobDetails' missing");
					return false;
				}
			}

			if (subTopic.equals(Constants.ACTIONJOB)) {
				
				if (!data.has(Constants.ACTION_PAYLOAD)) {
					System.out.println("'actionPayload' missing");
					return false;
				}
				
				if (!data.has(Constants.JOBDETAILS)) {
					System.out.println("'jobDetails' missing");
					return false;
				}
			}

		} catch (Exception e) {
			System.out.println(e);
			return false;
		}

		return true;
	}

	public static String calculatePercent(String totalMem, String freeMem) {
		try {
			
			String[] memory_parts = totalMem.split(" ");
			String[] free_memory_parts = freeMem.split(" ");

			float mem_percent = (Float.parseFloat(free_memory_parts[0]) / Float.parseFloat(memory_parts[0])) * 100;
			String[] memory_percent_parts = String.valueOf(mem_percent).split("\\.");

			return "" + memory_percent_parts[0] + "%";

		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}

	public static String getHeadStatus(boolean status) {
		if (status)
			return "open";
		else
			return "close";
	}

	public static String formatName(String propertyName) {
		try {
			
			if (!Utility.isNullOrEmpty(propertyName)) {
				return propertyName.toLowerCase().trim().replaceAll("[^a-zA-Z0-9]", "");
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}

	public static String downloadFromURL(String sourceURL, String targetDirectory) {
		try {
			
			URL url = new URL(sourceURL);
			String fileName = sourceURL.substring(sourceURL.lastIndexOf('/') + 1, sourceURL.length());
			Path targetPath = new File(targetDirectory + File.separator + fileName).toPath();
			File file = new File(targetPath.toString());
			if(!file.exists()) {
				Files.copy(url.openStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
				System.out.println("file downloaded at " + targetPath);
			}else {
				System.out.println("file file is already exists " + targetPath);
			}
			
			return targetPath.toString();
		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}

	public static String readDataFromUrl(String url) {
		String data = "";
		try {
			
			final InputStream fIn = new URL(url).openStream();
			BufferedReader myReader = new BufferedReader(new InputStreamReader(fIn));
			String aDataRow = "";
			
			while ((aDataRow = myReader.readLine()) != null) {
				data += aDataRow;
			}
			myReader.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}

	public static void prepareThingData(String thingId, TVModel printerModel) {
		try {
			
			JSONObject payload = new JSONObject();
			payload.put(Constants.SUBTOPIC, "thingData");

			JSONObject thingData = new JSONObject();
			thingData.put(Constants.THING_ID, thingId);
			thingData.put(Constants.CUSTOMERID, tvModel.getCustomerId());
			thingData.put("model", tvModel.getModelName());
			thingData.put("name", Settings.getThingName());
			//ios camlock 
			thingData.put("enableJobNotification", true);
			thingData.put("token", "0C075A988A948F7E0AB99B772CF667561A943761B5FFB1A80AF7BA42C632BBED");
			thingData.put("bundleId", "com.gears42.Camlock");
			thingData.put("pulseDevice", true);
			thingData.put(Constants.CONNECTOR_VERSION, "1.3");

			// properties
			JSONArray properties = new JSONArray();
	       
			properties.put(new JSONObject()
	                .put("label", "Device ID")
	                .put("value", tvModel.getThingId() != null ? tvModel.getThingId() : "")
	                .put("readOnly", true));
			
	        properties.put(new JSONObject()
	                .put("label", "Power Status")
	                .put("value", tvModel.getPowerStatus() != null ? tvModel.getPowerStatus() : "")
	                .put("readOnly", true));

	        properties.put(new JSONObject()
	                .put("label", "Current Channel")
	                .put("value", tvModel.getCurrentChannel() != null ? tvModel.getCurrentChannel() : "")
	                .put("readOnly", true));
	        

	        properties.put(new JSONObject()
	                .put("label", "Model Name")
	                .put("value", tvModel.getModelName() != null ? tvModel.getModelName() : "")
	                .put("readOnly", true));
	        
			JSONArray actions = new JSONArray();
			actions.put(new JSONObject()
	                .put("label", "Turn On")
	                .put("description", "Turn TV on")
	                .put("inputs", new JSONArray()));

	        actions.put(new JSONObject()
	                .put("label", "Turn Off")
	                .put("description", "Turn TV off")
	                .put("inputs", new JSONArray()));

	        actions.put(new JSONObject()
	                .put("label", "Change Volume")
	                .put("description", "Adjust volume")
	                .put("inputs", new JSONArray()
	                        .put(new JSONObject().put("name", "volume").put("type", "number"))));

	        actions.put(new JSONObject()
	                .put("label", "Change Channel")
	                .put("description", "Change TV channel")
	                .put("inputs", new JSONArray()
	                        .put(new JSONObject().put("name", "channel").put("type", "string"))));

	        

			thingData.put("properties", properties);
			thingData.put("actions", actions);

			payload.put(Constants.DATA, thingData);
			System.out.println(payload);
			MQTTManager.publish(thingId,payload.toString(),tvModel.getCustomerId());
			MQTTManager.publish(thingId,payload.toString(),printerModel.getCustomerId());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
//	
//	public static void createDummyThing() {
//		try {
//			String thingID = Settings.getThingId();
//			if(isNullOrEmpty(thingID)) {
//				thingID = UUID.randomUUID().toString();
//			}
//			String batterySerial = UUID.randomUUID().toString();
//			
//			PrinterModel model = new PrinterModel(thingID);
//			model.setBatteryPercentage("90");
//			model.setBatterySerial(batterySerial);
//			model.setBluetoothFriendlyName("627");
//			model.setDeviceUptime("00 days 00 hours 05 mins 29 secs");
//			model.setFirmwareVersion("V91.21.09Z");
//			model.setAvailablePhysicalMemory("8365056");
//			model.setTotalPhysicalMemory("8388608");
//			model.setAvailableStorageMemory("66830336");
//			model.setTotalStorageMemory("134217728");
//			model.setMapTimeToWaitForMoreData(1000);
//			model.setHeadStatus("close");
//			model.setMaxDataToWrite(1024);
//			model.setMaxTimeoutForRead(5000);
//			model.setModelName("Zebra ZQ511R dummy");
//			model.setPaperStatus("false");
//			model.setPrintSpeed("5.0");
//			model.setRibbonStatus("false");
//			model.setThingId(thingID);
//			model.setTotalJobs("0");
//			model.setMacAddress("aa:bb:cc:dd");
//			model.setCustomerId(Settings.getCustomerId());
//			model.setIsLogsEnabled("on");
//			model.setErrorPacketsReceived("0");
//			model.setTotalPacketsReceived("13890");
//			model.setErrorPacketsSent("2");
//			model.setTotalPacketsSent("6319");
//			model.setNetworkSpeed("65");
//			model.setTransmissionRate("65.0");
//			model.setSignalStrength("100");
//			printerModel = model;
//			MQTTManager.createMqttClient(thingID, model.getCustomerId(), Settings.getPassword());
//			Utility.prepareThingData(thingID,printerModel);
//			System.out.println("dummy thing created");
//
//			
//		} catch (Exception e) {
//			System.out.println(e);
//		}
//	}
//	
	public static void createDummyThing() {
		try {
			String thingID = Settings.getThingId();
			if(isNullOrEmpty(thingID)) {
				thingID = UUID.randomUUID().toString();
			}
			String batterySerial = UUID.randomUUID().toString();
			
			TVModel model = new TVModel();
			model.setThingId(thingID);
			model.setBluetoothFriendlyName("627");
			model.setDeviceUptime("00 days 00 hours 05 mins 29 secs");
			model.setFirmwareVersion("V91.21.09Z");
			model.setAvailableStorageMemory("66830336");
			model.setTotalStorageMemory("134217728");
			model.setModelName("Zebra ZQ511R dummy");
			model.setThingId(thingID);
			model.setMacAddress("aa:bb:cc:dd");
			model.setCustomerId(Settings.getCustomerId());
			model.setIsLogsEnabled("on");
			model.setNetworkSpeed("65");
			model.setSignalStrength("100");
			tvModel = model;
			MQTTManager.createMqttClient(thingID, model.getCustomerId(), Settings.getPassword());
			Utility.prepareThingData(thingID,tvModel);
			System.out.println("dummy thing created");

			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	
	public static String getDomain(String customerId) {
        try {
        	
            String payload = getServerPathXML(customerId);
            String response = postAPI(Constants.URL_GETDOMAIN, payload);
            
            if(!Utility.isNullOrEmpty(response)) {
            	
                int ind = response.indexOf("<Response>");
                response = response.substring(ind);
                DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                InputSource src = new InputSource();
                src.setCharacterStream(new StringReader(response));
                Document doc = builder.parse(src);
                String domain = doc.getElementsByTagName("DNS").item(0).getTextContent();

                return domain;
            }
            
        } catch(Exception e) {
        	System.out.println(e);
        }
        return null;
    }
	
	public static String postAPI(String url, String username, String password, String apikey, JSONObject payload){
        try{
        	
            URL u = new URL(url);
            HttpURLConnection http = (HttpURLConnection)u.openConnection();
            http.setRequestMethod("POST");
            http.setDoOutput(true);
            http.setRequestProperty("Content-Type", "application/json");
            http.setRequestProperty("Accept", "application/json, text/plain, */*");
            http.setRequestProperty("Authorization", "Basic " + Base64.getEncoder().encodeToString((username + ":" + password).getBytes()));
            http.setRequestProperty("ApiKey", apikey);

            OutputStream out = new BufferedOutputStream(http.getOutputStream());

            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out, "UTF-8"));
            writer.write(payload.toString());
            writer.flush();
            writer.close();
            out.close();

            http.connect();

            if (http.getResponseCode()/ Constants.RESPONSE_STATUS_OK == 1) {
            	
                BufferedReader br = new BufferedReader(new InputStreamReader((http.getInputStream())));
                StringBuilder sb = new StringBuilder();
                String output;
                while ((output = br.readLine()) != null) {
                    sb.append(output);
                }
                return sb.toString();

            }else{
            	System.out.println("api failed "+ http.getResponseCode());
            }
            
        } catch (Exception e){
        	System.out.println(e);
        }
        return null;
    }
	
	
	
	public static String postAPI(String url, JSONObject payload){
        try{
        	
            URL u = new URL(url);
            HttpURLConnection http = (HttpURLConnection)u.openConnection();
            http.setRequestMethod("POST");
            http.setDoOutput(true);
            http.setRequestProperty("Content-Type", "application/json");
            http.setRequestProperty("Accept", "application/json, text/plain, /");

            OutputStream out = new BufferedOutputStream(http.getOutputStream());

            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out, "UTF-8"));
            writer.write(payload.toString());
            writer.flush();
            writer.close();
            out.close();

            http.connect();

            if (http.getResponseCode()/ Constants.RESPONSE_STATUS_OK == 1) {
            	
                BufferedReader br = new BufferedReader(new InputStreamReader((http.getInputStream())));
                StringBuilder sb = new StringBuilder();
                String output;
                while ((output = br.readLine()) != null) {
                    sb.append(output);
                }
                return sb.toString();

            }else{
            	System.out.println("api failed "+ http.getResponseCode());
            }
        } catch (Exception e){
        	System.out.println(e);
        }
        return null;
    }
	
	public static String postAPI(String url, String payload){
        try{
        	
            URL u = new URL(url);
            HttpURLConnection http = (HttpURLConnection)u.openConnection();
            http.setRequestMethod("POST");
            http.setDoOutput(true);
            http.setRequestProperty("Accept", "application/json, text/plain, /");

            OutputStream out = new BufferedOutputStream(http.getOutputStream());

            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out, "UTF-8"));
            writer.write(payload.toString());
            writer.flush();
            writer.close();
            out.close();

            http.connect();

            if (http.getResponseCode()/ Constants.RESPONSE_STATUS_OK == 1) {
            	
                BufferedReader br = new BufferedReader(new InputStreamReader((http.getInputStream())));
                StringBuilder sb = new StringBuilder();
                String output;
                while ((output = br.readLine()) != null) {
                    sb.append(output);
                }
                return sb.toString();

            }else{
            	System.out.println("api failed "+ http.getResponseCode());
            }
            
        } catch (Exception e){
        	System.out.println(e);
        }
        return null;
    }
	
	public static String getServerPathXML(String customerId) {
		try {
			
			if (!isNullOrEmpty(customerId)) {
				final Document doc = XmlUtility.createNewDocument();
				final Element rootElement = doc.createElement("Request");
				doc.appendChild(rootElement);
				XmlUtility.addTextNode(doc, rootElement, "MsgType", "GetDomain");
				XmlUtility.addTextNode(doc, rootElement, "CustomerID", customerId.trim());
				return XmlUtility.docToString(doc);
			}
			
		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}
	
	public static String getBroker(String domain, String username, String password) {
        try {
        	
            JSONObject payload = new JSONObject();
            payload.put(Constants.CUSTOMERID, Utility.getBase64(Utility.getBase64(username)));
            payload.put(Constants.GATEWAYPASSWORD, Utility.getSHA512(password));
            
            return postAPI(Constants.URL_GETBROKER.replace("*DOMAIN*", domain), payload);
            
        } catch(Exception e) {
        	System.out.println(e);
        }
        return null;
    }
	
	public static String getCombineThingIDCustomerID(String thingId, String customerId) {
		return thingId + Constants.IDS_SEGREGATOR + customerId;
	}
	
	public static String getCustomerId(String value) {
		try {
			
			if(!Utility.isNullOrEmpty(value)) {
				return value.trim().split(Constants.CRED_SEGREGATOR)[0];
			}
			
		} catch(Exception e) {
        	System.out.println(e);
        }
		return null;
	}
	
    public static String extractThingId(String thingIdCustomerId)
    {
        if(thingIdCustomerId.contains(Constants.IDS_SEGREGATOR))
        {
            return thingIdCustomerId.split(Constants.IDS_SEGREGATOR)[0];
        }
        return null;
    }
    
    public static String extractCustomerId(String thingIdCustomerId)
    {
        if(thingIdCustomerId.contains(Constants.IDS_SEGREGATOR))
        {
            return thingIdCustomerId.split(Constants.IDS_SEGREGATOR)[1];
        }
        return null;
    }
	
	public static String getDeviceTime() {
        try
        {
            SimpleDateFormat format = new SimpleDateFormat(Constants.PATTERN_DATE_TIME);
            format.setTimeZone(TimeZone.getTimeZone("UTC"));
            return format.format(new Date());
        }
        catch (Exception e)
        {
            System.out.println("Exception while geting DeviceTime...");
            System.out.println(e);
        }
       return null;
    }

    public static String getTimeZone() {
        String timeZone = null;
        try
        {
        	TimeZone tz = TimeZone.getTimeZone("Asia/Kolkata");
            timeZone = tz.getID() + " (" + tz.getDisplayName(tz.observesDaylightTime(), TimeZone.SHORT) + ") ";
        }
        catch (Exception e)
        {
            System.out.println("Exception while reading TimeZone...");
            System.out.println(e);
        }
        return timeZone;
    }
    
    public static byte[] stringToBytes(final String string) {
		if (!Utility.isNullOrEmpty(string)) {
			try {
				return string.getBytes("UTF-8");
			} catch (UnsupportedEncodingException e) {
				return string.getBytes();
			}
		} else {
			return null;
		}
	}
    
    public static String toBase64String(final byte[] plainBinary) {
		if (plainBinary != null && plainBinary.length > 0) {
			return getBase64(bytesToString(plainBinary));
		} else {
			return null;
		}
	}
    
    public static byte[] fromBase64StringToBinary(final String textToDecrypt) {
		if (!Utility.isNullOrEmpty(textToDecrypt)) {
			return Base64.getDecoder().decode(textToDecrypt);
		} else {
			return null;
		}
	}
    
    public static String bytesToString(final byte[] bytes) {
		if (bytes != null && bytes.length > 0) {
			try {
				return new String(bytes, "UTF-8");
			} catch (UnsupportedEncodingException e) {
				return new String(bytes);
			}
		} else {
			return null;
		}
	}

	public static boolean uploadPrinterAllCVToS3(String thingId, String customerId, String key, String password) {
		File allCVFile = null;
		File zipFile = null;

		try {
			
			String allCV = "Printer ALLCV Configuration";

			allCVFile = File.createTempFile("allCVReport", ".txt");
			allCVFile.deleteOnExit(); // Schedule deletion on JVM exit

			try (FileWriter writer = new FileWriter(allCVFile)) {
				writer.write(allCV);
			}

			zipFile = new File(allCVFile.getParent(), "allCVReport.zip");
			zipFile.deleteOnExit(); // Schedule deletion of the zip file

			ZipParameters zipParameters = new ZipParameters();
			zipParameters.setCompressionMethod(CompressionMethod.DEFLATE); // Compression method
			zipParameters.setEncryptFiles(true); // Enable encryption
			zipParameters.setEncryptionMethod(EncryptionMethod.ZIP_STANDARD); // Set encryption method

			ZipFile zip = new ZipFile(zipFile, password.toCharArray());
			zip.addFile(allCVFile, zipParameters);

			URL url = new URL(key);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setDoOutput(true);
			connection.setRequestMethod("PUT");

			try (OutputStream s3OutputStream = connection.getOutputStream();
				FileInputStream fileInputStream = new FileInputStream(zipFile)) {

				byte[] buffer = new byte[4096];
				int bytesRead;
				while ((bytesRead = fileInputStream.read(buffer)) != -1) {
					s3OutputStream.write(buffer, 0, bytesRead);
				}

				s3OutputStream.flush();
			}

			if (connection.getResponseCode() == 200) {
				System.out.println("AllCV zip file uploaded successfully");
				return true;
			} else {
				System.out.println("Failed to upload AllCV zip file to S3. Response Code: " + connection.getResponseCode());
			}

		} catch (Exception e) {
			System.out.println("Error occurred while uploading AllCV zip file: " + e.getMessage());
			e.printStackTrace();
		} finally {
			if (allCVFile != null && allCVFile.exists()) {
				allCVFile.delete();
			}
			if (zipFile != null && zipFile.exists()) {
				zipFile.delete();
			}
		}

		return false;
	}
	
	public static boolean uploadToS3(String thingId, String customerId, String key) {
	    boolean keepRunning = true;
	    int i = 0;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        OutputStream s3OutputStream = null;
        HttpURLConnection connection = null;

        try (FileInputStream fileInputStream = new FileInputStream("C:\\Users\\mohith.varma\\Downloads\\Printer log report (6).txt")) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        } catch (IOException e) {
            return false;
        }
        try {
        	// Convert outputStream to a string and filter out lines containing "customerId;;;"
	        String logContent = outputStream.toString("UTF-8");
	        String filteredContent = Arrays.stream(logContent.split("\n"))
	                .filter(line -> !line.contains(customerId + ";;;"))
	                .collect(Collectors.joining("\n"));
	
	        // Write the filtered content back to outputStream
	        outputStream.reset(); // Clear existing content
	        outputStream.write(filteredContent.getBytes("UTF-8"));
	
	        // Upload to S3
	        URL url = new URL(key);
	        connection = (HttpURLConnection) url.openConnection();
	        connection.setDoOutput(true);
	        connection.setRequestMethod("PUT");
	        connection.setConnectTimeout(5000); // Adjust timeout as needed
	        connection.setReadTimeout(5000);
	
	        s3OutputStream = connection.getOutputStream();
	        s3OutputStream.write(outputStream.toByteArray());
	        s3OutputStream.flush();
	
	        int responseCode = connection.getResponseCode();
	        if (responseCode == 200) {
	        	System.out.println("Mock log file uploaded successfully to S3.");
	            keepRunning = false;
	            return true;
	        } else {
	        	System.out.println("Upload failed");
	        }
        } catch (Exception e) {
			System.out.println("Error occurred while uploading file: " + e.getMessage());
			e.printStackTrace();
		}

	    return false;
	}

}

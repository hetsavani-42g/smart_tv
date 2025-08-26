package com.gears42.printertest;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

public class Settings {
	private static final Properties prop = new Properties();

	public static boolean load() {
		File file = new File(Constants.CONFIG_FILE);
		System.out.println("File absolute path : "+ file.getAbsolutePath());
		System.out.println("File path : "+ file.getPath());
		
		try (final InputStream input = new FileInputStream(Constants.CONFIG_FILE)) {
			prop.load(input);
			
			System.out.println("Settings");
			for(Object key : prop.keySet()) {
				System.out.println(key.toString() +":"+prop.get(key));
			}
			return true;
		} catch (final Exception e) {
			System.out.println("Exception at "+e.getStackTrace()[0].getMethodName());
			System.out.println(e);
		}
		return false;
	}

	private static String getStringProperty(final String propertyName, final String defaultValue) {
		String value = prop.getProperty(propertyName, defaultValue);
		if (value != null) {
			return value.trim();
		}
		return defaultValue;
	}

	private static boolean getBooleanProperty(final String propertyName, final boolean defaultValue) {
		return Boolean.parseBoolean(getStringProperty(propertyName, String.valueOf(defaultValue)));
	}

	private static int getIntegerProperty(final String propertyName, final int defaultValue) {
		try {
			String strValue = getStringProperty(propertyName, String.valueOf(defaultValue));
			if (!Utility.isNullOrEmpty(strValue)) {
				return Integer.parseInt(strValue);
			}
		} catch (final Exception e) {
			System.out.println( e);
		}
		return defaultValue;
	}
	
	private static void setStringProperty(final String propertyName, final String stringValue) {
		setStringProperty(propertyName, stringValue, false);
	}

	private static void setStringProperty(final String propertyName, final String stringValue, final boolean skipLoad) {
		synchronized (prop) {
			final String newValue = stringValue;
			final String oldValue = (String) prop.setProperty(propertyName, newValue);
			if (!newValue.equals(oldValue)) {
				if (!save()) {
					System.out.println("Warning: Cannot save to Config file");
				}
				if (!skipLoad) {
					if (!load()) {
						System.out.println("Warning: Cannot re-load Config file");
					}
				}
			}
		}
	}
	
	public static String getBrokerURL() {
		return getStringProperty("broker_url", "127.0.0.1");
	}
	
	public static int getBrokerPort() {
		return getIntegerProperty("broker_port", 1883);
	}

	public static String getThingIdAppender() {
		return getStringProperty("thingid_appender", "");
	}

	public static boolean isTLSEnable() {
		return getBooleanProperty("isTLS", true);
	}
	
	public static int getThredPollCount() {
		return getIntegerProperty("thread_poll", 50);
	}
	
	public static int getDeviceInfoInterval() {
		return getIntegerProperty("compliance_info_interval", 1);
	}
	
	public static String getThingId() {
		return getStringProperty("thingid", "123456");
	}
	public static String getCustomerId() {
		return getStringProperty("customerid", "1");
	}
	public static String getPassword() {
		return getStringProperty("password", "42Gears@123");
	}
	public static String getThingName() {
		return getStringProperty("name", "Zebra Printer Dummy");
	} 
//	1000 * 60 * 30
	
	public static boolean save() {
		synchronized (prop) {
			try (final OutputStream output = new BufferedOutputStream(new FileOutputStream(Constants.CONFIG_FILE))) {
				prop.store(output,"Printer Server Configuration");
				return true;
			} catch (final Exception e) {
				System.out.println(e);
			}
		}
		return false;
	}
}

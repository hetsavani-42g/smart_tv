//package com.gears42.printertest;
//
//
//public class TVModel {
//    private String deviceId;
//    private String name;
//    private String model;
//    private String firmwareVersion;
//    private boolean isOn;
//    private int volume;
//    private String currentChannel;
//
//    public TVModel() {
//        this.deviceId = "TV-" + ((int)(Math.random()*1000));
//        this.name = "Gears42 Smart TV";
//        this.model = "GX-500";
//        this.firmwareVersion = "FW-1.0.0";
//        this.isOn = false;
//        this.volume = 10;
//        this.currentChannel = "N/A";
//    }
//
//    // Getters & Setters
//    public String getDeviceId() { return deviceId; }
//    public String getName() { return name; }
//    public String getModel() { return model; }
//    public String getFirmwareVersion() { return firmwareVersion; }
//    public void setFirmwareVersion(String firmwareVersion) { this.firmwareVersion = firmwareVersion; }
//    public boolean isOn() { return isOn; }
//    public void setOn(boolean on) { isOn = on; }
//    public int getVolume() { return volume; }
//    public void setVolume(int volume) { this.volume = volume; }
//    public String getCurrentChannel() { return currentChannel; }
//    public void setCurrentChannel(String currentChannel) { this.currentChannel = currentChannel; }
//}
package com.gears42.printertest;

public class TVModel {
	private String thingId;
	private String modelName;
	private String firmwareVersion;
	private String macAddress;
	private String ipAddress = "0.0.0.0";
	private String connectionType = "Wireless";
	private String screenResolution;       // e.g., 3840x2160
	private String screenSize;             // e.g., 55 inches
	private String powerStatus;            // ON / OFF / Standby
	private String volumeLevel;            // e.g., 0 - 100
	private String currentInputSource;     // HDMI1, HDMI2, AV, etc.
	private String currentChannel;
	private String softwareVersion;
	private String availableStorageMemory;
	private String totalStorageMemory;
	private String availableRAM;
	private String totalRAM;
	private String signalStrength;
	private String networkSpeed;
	private String lastAlert = "N/A";
	private String isLogsEnabled;
	private String deviceUptime;
	private String customerId;
	private String bluetoothFriendlyName;
	private String name;

//	public TVModel(String thingId) {
//		this.thingId = thingId;
//	}

	public TVModel() {
		
	}
	
	public String getName() {
		if(!Utility.isNullOrEmpty(this.name)) {
			return name;
		}else {
			return "SmartTV " + Settings.getThingId();
		}
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getThingId() {
		return thingId;
	}

	public void setThingId(String thingId) {
		this.thingId = thingId;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public String getFirmwareVersion() {
		return firmwareVersion;
	}

	public void setFirmwareVersion(String firmwareVersion) {
		this.firmwareVersion = firmwareVersion;
	}

	public String getMacAddress() {
		return macAddress;
	}

	public void setMacAddress(String macAddress) {
		this.macAddress = macAddress;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}

	public String getScreenResolution() {
		return screenResolution;
	}

	public void setScreenResolution(String screenResolution) {
		this.screenResolution = screenResolution;
	}

	public String getScreenSize() {
		return screenSize;
	}

	public void setScreenSize(String screenSize) {
		this.screenSize = screenSize;
	}

	public String getPowerStatus() {
		return powerStatus;
	}

	public void setPowerStatus(String powerStatus) {
		this.powerStatus = powerStatus;
	}

	public String getVolumeLevel() {
		return volumeLevel;
	}

	public void setVolumeLevel(String volumeLevel) {
		this.volumeLevel = volumeLevel;
	}

	public String getCurrentInputSource() {
		return currentInputSource;
	}

	public void setCurrentInputSource(String currentInputSource) {
		this.currentInputSource = currentInputSource;
	}

	public String getCurrentChannel() {
		return currentChannel;
	}

	public void setCurrentChannel(String currentChannel) {
		this.currentChannel = currentChannel;
	}

	public String getSoftwareVersion() {
		return softwareVersion;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	public String getAvailableStorageMemory() {
		return availableStorageMemory;
	}

	public void setAvailableStorageMemory(String availableStorageMemory) {
		this.availableStorageMemory = availableStorageMemory;
	}

	public String getTotalStorageMemory() {
		return totalStorageMemory;
	}

	public void setTotalStorageMemory(String totalStorageMemory) {
		this.totalStorageMemory = totalStorageMemory;
	}

	public String getAvailableRAM() {
		return availableRAM;
	}

	public void setAvailableRAM(String availableRAM) {
		this.availableRAM = availableRAM;
	}

	public String getTotalRAM() {
		return totalRAM;
	}

	public void setTotalRAM(String totalRAM) {
		this.totalRAM = totalRAM;
	}

	public String getSignalStrength() {
		return signalStrength;
	}

	public void setSignalStrength(String signalStrength) {
		this.signalStrength = signalStrength;
	}

	public String getNetworkSpeed() {
		return networkSpeed;
	}

	public void setNetworkSpeed(String networkSpeed) {
		this.networkSpeed = networkSpeed;
	}

	public String getLastAlert() {
		return lastAlert;
	}

	public void setLastAlert(String lastAlert) {
		this.lastAlert = lastAlert;
	}

	public String getIsLogsEnabled() {
		return isLogsEnabled;
	}

	public void setIsLogsEnabled(String isLogsEnabled) {
		this.isLogsEnabled = isLogsEnabled;
	}

	public String getDeviceUptime() {
		return deviceUptime;
	}

	public void setDeviceUptime(String deviceUptime) {
		this.deviceUptime = deviceUptime;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getBluetoothFriendlyName() {
		return bluetoothFriendlyName;
	}

	public void setBluetoothFriendlyName(String bluetoothFriendlyName) {
		this.bluetoothFriendlyName = bluetoothFriendlyName;
	}
}

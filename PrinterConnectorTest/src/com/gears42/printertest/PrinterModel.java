package com.gears42.printertest;

public class PrinterModel {
	private String thingId;
	private String headStatus;
//	private String headCold;
//	private String headHot;
	private String paperStatus;
	private String ribbonStatus;
	private String printSpeed;
	private Integer mapTimeToWaitForMoreData;
	private Integer maxTimeoutForRead;
	private Integer MaxDataToWrite;
	private String BatteryPercentage;
	private String DeviceUptime;
	private String TotalJobs;
	private String BluetoothFriendlyName;
	private String modelName;
	private String batterySerial;
	private String firmwareVersion;
	private String macAddress;
	private String customerId;
	private String totalPhysicalMemory;
	private String availablePhysicalMemory;
	private String totalStorageMemory;
	private String availableStorageMemory;
	private String connectionType = "Wireless";
	private String IPAddress = "0.0.0.0";
	private String lastAlert = "N/A";
	private String name;
	private String isLogsEnabled;
	private String errorPacketsReceived;
	private String totalPacketsReceived;
	private String errorPacketsSent;
	private String totalPacketsSent;
	private String networkSpeed;
	private String transmissionRate;
	private String signalStrength;

	public String getName() {
		if(!Utility.isNullOrEmpty(this.name)) {
			return name;
		}else {
			return "Zebra Printer "+Settings.getThingId();
		}
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTotalPhysicalMemory() {
		return totalPhysicalMemory;
	}

	public void setTotalPhysicalMemory(String totalPhysicalMemory) {
		this.totalPhysicalMemory = totalPhysicalMemory;
	}

	public String getAvailablePhysicalMemory() {
		return availablePhysicalMemory;
	}

	public void setAvailablePhysicalMemory(String availablePhysicalMemory) {
		this.availablePhysicalMemory = availablePhysicalMemory;
	}

	public String getTotalStorageMemory() {
		return totalStorageMemory;
	}

	public void setTotalStorageMemory(String totalStorageMemory) {
		this.totalStorageMemory = totalStorageMemory;
	}

	public String getAvailableStorageMemory() {
		return availableStorageMemory;
	}

	public void setAvailableStorageMemory(String availableStorageMemory) {
		this.availableStorageMemory = availableStorageMemory;
	}

	public PrinterModel(String thingId) {
		this.thingId = thingId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getMacAddress() {
		return macAddress;
	}

	public void setMacAddress(String macAddress) {
		this.macAddress = macAddress;
	}

	public String getFirmwareVersion() {
		return firmwareVersion;
	}

	public void setFirmwareVersion(String firmwareVersion) {
		this.firmwareVersion = firmwareVersion;
	}

	public String getBatterySerial() {
		return batterySerial;
	}

	public void setBatterySerial(String batterySerial) {
		this.batterySerial = batterySerial;
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public String getThingId() {
		return thingId;
	}

	public void setThingId(String thingId) {
		this.thingId = thingId;
	}

	public String getPrintSpeed() {
		return printSpeed;
	}

	public void setPrintSpeed(String printSpeed) {
		this.printSpeed = printSpeed;
	}

	public Integer getMapTimeToWaitForMoreData() {
		return mapTimeToWaitForMoreData;
	}

	public void setMapTimeToWaitForMoreData(Integer mapTimeToWaitForMoreData) {
		this.mapTimeToWaitForMoreData = mapTimeToWaitForMoreData;
	}

	public Integer getMaxTimeoutForRead() {
		return maxTimeoutForRead;
	}

	public void setMaxTimeoutForRead(Integer maxTimeoutForRead) {
		this.maxTimeoutForRead = maxTimeoutForRead;
	}

	public Integer getMaxDataToWrite() {
		return MaxDataToWrite;
	}

	public void setMaxDataToWrite(Integer maxDataToWrite) {
		MaxDataToWrite = maxDataToWrite;
	}

	public String getBatteryPercentage() {
		return BatteryPercentage;
	}

	public void setBatteryPercentage(String batteryPercentage) {
		BatteryPercentage = batteryPercentage;
	}

	public String getDeviceUptime() {
		return DeviceUptime;
	}

	public void setDeviceUptime(String deviceUptime) {
		DeviceUptime = deviceUptime;
	}

	public String getTotalJobs() {
		return TotalJobs;
	}

	public void setTotalJobs(String totalJobs) {
		TotalJobs = totalJobs;
	}

	public String getBluetoothFriendlyName() {
		return BluetoothFriendlyName;
	}

	public void setBluetoothFriendlyName(String bluetoothFriendlyName) {
		BluetoothFriendlyName = bluetoothFriendlyName;
	}

	public String getHeadStatus() {
		return headStatus;
	}

	public void setHeadStatus(String headStatus) {
		this.headStatus = headStatus;
	}

	public String getPaperStatus() {
		return paperStatus;
	}

	public void setPaperStatus(String paperStatus) {
		this.paperStatus = paperStatus;
	}

	public String getRibbonStatus() {
		return ribbonStatus;
	}

	public void setRibbonStatus(String ribbonStatus) {
		this.ribbonStatus = ribbonStatus;
	}

	public String getConnectionType() {
		return this.connectionType;
	}

	public void setConnectionType(String connectionTypeVal) {
		this.connectionType = connectionTypeVal;
	}

	public String getIPAddress() {
		return this.IPAddress;
	}

	public void setIPAddress(String IPAddressVal) {
		this.IPAddress = IPAddressVal;
	}
	
//	public String getHeadCold() {
//		return headCold;
//	}
//
//	public void setHeadCold(String headCold) {
//		this.headCold = headCold;
//	}
//
//	public String getHeadHot() {
//		return headHot;
//	}
//
//	public void setHeadHot(String headHot) {
//		this.headHot = headHot;
//	}
	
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

	public String getErrorPacketsReceived() {
		return errorPacketsReceived;
	}

	public void setErrorPacketsReceived(String errorPacketsReceived) {
		this.errorPacketsReceived = errorPacketsReceived;
	}

	public String getTotalPacketsReceived() {
		return totalPacketsReceived;
	}

	public void setTotalPacketsReceived(String totalPacketsReceived) {
		this.totalPacketsReceived = totalPacketsReceived;
	}

	public String getErrorPacketsSent() {
		return errorPacketsSent;
	}

	public void setErrorPacketsSent(String errorPacketsSent) {
		this.errorPacketsSent = errorPacketsSent;
	}

	public String getTotalPacketsSent() {
		return totalPacketsSent;
	}

	public void setTotalPacketsSent(String totalPacketsSent) {
		this.totalPacketsSent = totalPacketsSent;
	}

	public String getNetworkSpeed() {
		return networkSpeed;
	}

	public void setNetworkSpeed(String networkSpeed) {
		this.networkSpeed = networkSpeed;
	}

	public String getTransmissionRate() {
		return transmissionRate;
	}

	public void setTransmissionRate(String transmissionRate) {
		this.transmissionRate = transmissionRate;
	}

	public String getSignalStrength() {
		return signalStrength;
	}

	public void setSignalStrength(String signalStrength) {
		this.signalStrength = signalStrength;
	}

}

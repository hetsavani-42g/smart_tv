package com.gears42.printertest;


public class Constants {
	//change for local
//	final static String CONFIG_FILE = "/opt/zebraprinter.conf";
	final static String CONFIG_FILE = "zebraprinter.conf";
	final static int PRINTER_WEBSOCKET_PORT = 11995;
	final static int BROKERPORT = 1883;
	final static String BROKER_USERNAME = "1";
	final static String BROKER_PASSWORD = "Testing@123";
	public static final String CYPHER_KEY = "7173Tt%E!cO@k15b";
	public static final String CYPHER_VECTOR = "z2K4$JWtRmT3^kSz";
	final static String UPDATE = "update";
	final static String PROPERTYJOB = "propertyJob";
	final static String ACTIONJOB = "actionJob";
	public static final String SUBTOPIC = "subTopic";
    public static final String DATA = "data";
    public static final String JOBDETAILS = "jobDetails";
    public static final String PROPERTY_PAYLOAD = "propertyPayload";
    public static final String ACTION_PAYLOAD = "actionPayload";
    public static final String JOB_DETAILS = "jobDetails";
    public static final String ACTIONNAME = "actionName";
    public final static String CONNECTORTODEVICE = "CONNECTORTODEVICE/";
    public final static String DEVICETOCONNECTOR = "DEVICETOCONNECTOR";
    public static final String CUSTOMERID = "customerId";
    public static final String THING_ID = "thingId";
    public static final String ALERT_TYPE = "alertType";
    public static final String CONNECTOR_NAME = "connectorName";
    public static final String CONNECTOR_VERSION = "connectorVersion";
    public static final String UPDATERESPONSE = "updateResponse";
    public static final String IS_SUCCESS = "isSuccess";
    public static final String PROPERTYJOBRESPONSE = "propertyJobResponse";
    public static final int MAX_ACTION_RETRY = 3;
    public static final String DOWNLOAD_FILEPATH = "/tmp/connector/";
    public static final String DELETE_DEVICE = "DeleteDevice";
    public static final String DELETE_DEVICE_RESPONSE = "DeleteDeviceResponse";
    public static final String REASON = "reason";
    public static final String REGISTRATION_FAILED = "registrationFailed";
    public static final String NAME_CHANGE ="nameChange";
    public static final String NAME_CHANGE_JOB_PAYLOAD = "nameChangeJobPayload";
    public static final String NAME_CHANGE_RESPONSE = "nameChangeResponse";
    public static final String DEVICE_NAME = "deviceName";
    public static final String SECRET_PASSWORD = "secretPassword";
    public static final String GATEWAYPASSWORD = "gatewayPassword";
    public static final String INVALID_PASSWORD = "INVALID PASSWORD";
    public static final String INVALID_REQUEST = "INVALID REQUEST";
    public static final String GATEWAY_DISABLED = "GATEWAY DISABLED";
    public static final String GATEWAY_DISABLED_TOPIC = "broadcast";
    public static final String DISCONNECTED = "disconnected";
    public static final String PROPERTIES = "properties";
    public static final String INPUTS = "inputs";
    public static final String ACATIONJOBRESPONSE = "actionJobResponse";
    public static final String COMPLIANCE_UPDATE = "COMPLIANCE_UPDATE";
    public static final String CRED_SEGREGATOR = ";;;";
    public static final String IDS_SEGREGATOR = "/";
    public static final String CRED_FILE_PATH = "E:42GEARSCRED.TXT";
    public static final String INIT_PRINTER_NAME = "Zebra Printer ";
    public static final String TROUBLESHOOT_JOB ="troubleShootJob";
    public static final String TROUBLESHOOT_PAYLOAD ="troubleShootPayload";
    public static final String S3_PATH ="S3Path";
    public static final String GET_S3_UPLOAD_URL ="GetS3UploadURL";
    public static final String S3_BASE_URL ="S3BaseURL";
    public static final String FILE_SIZE ="FileSize";
    public static final String GET_S3_UPLOAD_URL_RESPONSE = "GetS3UploadURLResponse";
    public static final String UPLOAD_URL = "UploadURL";
    public static final String UPLOAD_LOGS_RESPONSE = "uploadLogsResponse";
    
    public static final String BLUETOOTH_NAME = "Bluetooth Nameeeeeeeeee";
    public static final String TIMEDOUT_FOR_READ = "Timeout for Read";
    public static final String MAX_DATA_TO_WRITE = "Max Data to Write(Bytes)";
    public static final String TIME_WAIT_FOR_DATA = "Time wait for Data";
    public static final String PRINTER_HEAD_STATUS = "Printer Head Status";
    public static final String PAPER_OUT = "Paper Out";
    public static final String RIBBON_OUT_STATUS = "Ribbon Out Status";
    public static final String PRINT_SPEED = "Print Speed";
    public static final String BATTERY = "BatteryPercent";
    public static final String DEVICE_UPTIME = "Device Uptime";
    public static final String TOTAL_JOBS_APPLIED = "Total Jobs Applied";
    public static final String FREE_RAM = "Free Ram";
    public static final String FREE_MEMORY = "Free Memory";
    public static final String MODEL_NAME = "Model Name";
    public static final String BATTERY_SERIAL = "Battery Serial";
    public static final String FIRMWARE_VERSION = "Firmware Version";
    public static final String MAC_ADDRESS = "MAC Address";
    public static final String SERIAL_NUMBER = "SERIAL_NUMBER";
    public static final String CHARGING_STATUS = "Charging Status";
    public static final String CONNECTION_TYPE = "Connection Type";
    public static final String IP_ADDRESS = "IP Address";
    public static final String CUSTOM_LINK_NAME = "ip.http.custom_link_url";
    public static final String PRODUCT_NAME = "device.product_name";
    public static final String MEDIA_SPEED = "media.speed";
    public static final String POWER_SERIAL_NUMBER = "power.serial_number";
    public static final String POWER_PERCENT_FULL = "power.percent_full";
    public static final String PRINTER_DEVICE_UPTIME = "device.uptime";
    public static final String DEVICE_TOTAL_JOBS = "device.job_log.total_jobs";
    public static final String MEMORY_RAM_SIZE = "memory.ram_size";
    public static final String AVAILABLE_PHYSICAL_MEMORY = "AvailablePhysicalMemory";
    public static final String TOTAL_PHYSICAL_MEMORY = "TotalPhysicalMemory";
    public static final String AVAILABLE_STORAGE_MEMORY = "AvailableStorageMemory";
    public static final String TOTAL_STORAGE_MEMORY = "TotalStorageMemory";
    public static final String MEMORY_RAM_FREE = "memory.ram_free";
    public static final String MEMORY_FLASH_SIZE = "memory.flash_size";
    public static final String MEMORY_FLASH_FREE = "memory.flash_free";
    public static final String BLUETOOTH_FRIENDLY_NAME = "bluetooth.friendly_name";
    public static final String AAPL_NAME = "appl.name";
    public static final String CARD_MAC_ADDRESS = "card.mac_addr";
    public static final String IP_ADDR = "ip.addr";
    public static final String INTERFACE_TYPE = "Interface Type";
    public static final String LAST_ALERT = "Last Alert";
    public static final String DEVICE_TIME_ZONE = "DeviceTimeZone";
    public static final String DEVICE_DATE_TIME = "DeviceDateTime";
    public static final String PATTERN_DATE_TIME = "MM/dd/yy HH:mm:ss"; //prod
//    public static final String PATTERN_DATE_TIME = "dd/MM/yy HH:mm:ss";
    
    public static final String ZPL_CONFIGURATION = "ZPL Configuration";
    public static final String ZPL_CONFIGURATION_DESCRIPTION = "Send ZPL Commands";
    public static final String ZPL_CONFIGURATION_FILE = "ZPL File Configuration";
    public static final String ZPL_CONFIGURATION_FILE_DESCRIPTION = "Send ZPL Commands using file";
    public static final String ZPL_DATA = "ZPLData";
    public static final String JOB_MODIFYID = "jobModifyId";
    public static final String URL = "Url";
    public static final String FILE_TRASNFER = "Transfer File";
    public static final String FILE_TRASNFER_DESCRIPTION = "Transfer file to Printer";
    public static final String UPGRADE_FIRMWARE = "Firmware Update";
    public static final String UPGRADE_FIRMWARE_DESCRIPTION = "Firmware Update of Zebra Printer";
    
    public static final String URL_GETBROKER = "https://*DOMAIN*/mqttgateway/brokerurl";
    public static final String URL_GETDOMAIN = "https://suremdm.42gears.com/deviceservices.ashx";
    public static final int RESPONSE_STATUS_OK = 200;
    public static final String REMOVE_CRED_FILE = "! U1 do \"file.delete\" \"E:CRED.TXT\"";
    
    public static final String REMOVE_PRINTER = "! U1 setvar \"weblink.ip.conn1.location\" \"\" \r\n"
			+ "\r\n"
			+ "! U1 setvar \"weblink.enable\" \"off\"\r\n"
			+ "\r\n"
			+ "! U1 setvar \"weblink.ip.conn1.test.test_on\" \"\"\r\n"
			+ "\r\n"
			+ "! U1 setvar \"weblink.ip.conn1.test.retry_interval\" \"\"\r\n"
			+ "\r\n"
			+ "! U1 setvar \"device.reset\" \"\"";
    
    public static final String username = "sa";
	public static final String password = "42Gears@123";
    public static final String LOGS_ENABLED = "Logs Enabled";
    public static final String ERROR_PACKETS_RECEIVED = "Error Packets Received";
    public static final String TOTAL_PACKETS_RECEIVED = "Total Packets Received";
    public static final String ERROR_PACKETS_SENT = "Error Packets Sent";
    public static final String TOTAL_PACKETS_SENT = "Total Packets Sent";
    public static final String NETWORK_SPEED = "Network Speed(Mbps)";
    public static final String TRANSMISSION_RATE = "Transmission Rate";
    public static final String SIGNAL_STRENGTH = "Signal Strength(%)";
    public static final String PASSWORD_KEY = "password";
    



}

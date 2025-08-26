package com.gears42.printertest;

public class Application {
	public static boolean keepRunning = false;
	public static void main(String[] args) {
		if (!Settings.load()) {
			System.out.println("Config file is not present");
			keepRunning = false;
			return;
		}
		Utility.createDummyThing();
		keepRunning = true;
		while(keepRunning) {
			try {
				Thread.sleep(180*1000);
				if(MQTTManager.client.getState().isConnected()) {
					Utility.prepareThingData(Settings.getThingId(),Utility.tvModel);
				}
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

}

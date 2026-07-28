package sim.toolkit;

import java.io.*;
import java.net.*;
import java.util.Arrays;
import java.nio.file.*;
public class EnvelopeHandler{

    private static EnvelopeHandler instance = new EnvelopeHandler();
    private EnvelopeHandler(){}

    public static EnvelopeHandler getTheHandler() {
	    return instance;
    }
    public static byte getItemIdentifier(){

		byte[] apdu = APDUCommand.getAPDU();
        //if APDU command is long enough to have item identifier
		if (apdu.length < 6){
	    	return 0;
		}	
		//get length of the data
		int lc = apdu[4] & 0xFF;
        //copy the data into a separate array
		byte[] data = Arrays.copyOfRange(apdu, 5, 5 +lc);
		

		for (int i = 0; i< data.length; i++){
			//returns the item ID
	    	if ((data[i] & 0xFF) == 0x90 && (data[i+1] & 0xFF) == 0x01) {
	        	return data[i+2];
	    	}
		}
		return 0;
    }
}
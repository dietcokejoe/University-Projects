import java.io.*;
import java.net.*;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.File;
import java.lang.reflect.Method;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.*;
import javaapplets.*;
import javacard.framework.*;
import sim.toolkit.*;

public class processEnvelope{

	//set up instance of processEnvelope
    private static processEnvelope instance = new processEnvelope();
    private processEnvelope(){}

    public static processEnvelope getTheHandler() {
	    return instance;
    }

    public static byte[] main(byte[] apdu) throws Exception{
		//save the current apdu command to the text file
		APDUCommand.setAPDU(apdu);

		//get the list of applets
        ArrayList<Applet> applets = AppletManager.getApplets();
		
		//Set up the envelope handler
        EnvelopeHandler envHdlr = EnvelopeHandler.getTheHandler();
		//intialise response
        byte[] response ={};

		//for each applet run processToolkit
		for (int i = 0; i < applets.size(); i++){
			if (apdu.length > 5){
				applets.get(i).processToolkit(apdu[5]);
				//If the applet has changed the APDU command - it is now a response APDU and returns that
				if (!Arrays.equals(apdu, APDUCommand.getAPDU())){
					return APDUCommand.getAPDU();
				}
			}
			
		}
		//if no applets gave a response then respond with default
		response = new byte[1];
		response[0] = 2;
        return response;
        
    }
}
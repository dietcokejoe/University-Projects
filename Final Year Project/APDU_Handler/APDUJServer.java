import java.io.*;
import java.net.*;
import java.util.Arrays;
import java.util.HexFormat;
import java.io.File;
import java.util.ArrayList;
import javaapplets.*;
import java.lang.reflect.Method;
import javacard.framework.*;
public class APDUJServer {
    public static void main(String args[]) throws Exception {
		//Load the applets
		AppletManager.loadApplets();
		ArrayList<Applet> applets = AppletManager.getApplets();

		//Set up the server 
        int portnum = 5100;
        ServerSocket welcomeSocket = new ServerSocket(portnum);
        while(true){
			//Connect to the server
    		Socket clientfd = welcomeSocket.accept();

	    	//Setting up reading and writing
		    DataInputStream inFromClient = new DataInputStream(clientfd.getInputStream());
        	DataOutputStream outToClient = new DataOutputStream(clientfd.getOutputStream());

        	//Read APDU length
			int len = inFromClient.readUnsignedShort();

	    	//Read APDU input
	    	byte[] apdu = new byte[len];
	    	inFromClient.readFully(apdu);

			//Prepare APDU response
			byte[] response;

			//if APDU is less than 5 bytes don't process it
			if (apdu.length < 5){
				response = new byte[1];
				response[0] = 2;
			}
			//if it is an envelope command
	    	else if (isEnvelope(apdu)) {
				processEnvelope proc = processEnvelope.getTheHandler();
				response = proc.main(apdu);
	    	}
			//if it is a status command
			else if (isStatus(apdu)){
				//change page
				processStatus proc = processStatus.getTheHandler();
				response = proc.main(apdu);
			}
			//if it is not an envelope or status command
	    	else{
				response = new byte[1];
				response[0] = 2;
	    	}

			//Close the client
			outToClient.write(response);
			outToClient.flush();
			inFromClient.close();
			outToClient.close();
        	clientfd.close();

        }
    }


    private static boolean isEnvelope(byte[] apdu){
		if (apdu.length >= 2){
	    	//0x80 means it is not interindustry and 0xC2 means its an envelope byte. 
	    	if (apdu[0] == (byte) 0x80 && apdu[1] == (byte) 0xC2){
	        	return true;
	   		}
		}
		return false;
    }
	private static boolean isStatus(byte[] apdu){
		if (apdu.length >= 2){
	    	//0x80 means it is not interindustry and 0xF2 means its a status byte.
	    	if (apdu[0] == (byte) 0x80 && apdu[1] == (byte) 0xF2){
	        	return true;
	   		}
		}
		return false;
    }

}

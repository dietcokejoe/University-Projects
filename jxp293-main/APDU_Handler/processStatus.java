import java.util.Arrays;
import java.util.ArrayList;
import javaapplets.*;
import sim.toolkit.*;
import javacard.framework.*;
public class processStatus{

    private static processStatus instance = new processStatus();
    private processStatus(){}

    public static processStatus getTheHandler() {
	    return instance;
    }

    public static byte[] main(byte[] apdu) throws Exception{
		//get the applets and the names
        byte[] response;
        ArrayList<Applet> applets = AppletManager.getApplets();
		byte[] appletbytes[] = new byte[applets.size()][];
		ArrayList<byte[]> appletNames = AppletNames.getNames();
		
		//load the applet names into a byte array
		int currentapplet = 0;
		for (byte[] name : appletNames){
			if (name != null){
				appletbytes[currentapplet] = name;
				currentapplet ++;
			}
    	}

		//Use the ChangePageHandler to get the APDU response
        ChangePageHandler ChPaHdlr = ChangePageHandler.getTheHandler();   
        ChPaHdlr.changePage(appletbytes);
        byte[] tlv = ChPaHdlr.getBuffer();
		//add header to command
        response = new byte[tlv.length + 2];
	    response[0] = (byte)0xD0;
        response[1] = (byte) tlv.length;
        System.arraycopy(tlv, 0, response, 2, tlv.length);
		//return the response command
		return response;
	}
}
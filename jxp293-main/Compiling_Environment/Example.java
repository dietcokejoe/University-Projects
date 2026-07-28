import javacard.framework.*;
import sim.toolkit.*;

public class Example extends Applet implements ToolkitInterface, ToolkitConstants {
    public byte helloMenuItem;
    static byte[] beforePushed =  new byte[] { 'E' , 'x' , 'a' , 'm' , 'p', 'l', 'e' };
    static byte[] afterPushed = new byte[] { 'N' , 'e' , 'w' };
    
    private Example(){
        ToolkitRegistry reg = ToolkitRegistry.getEntry();
        helloMenuItem = reg.initMenuEntry(beforePushed, (short)0, (short)beforePushed.length, PRO_CMD_SELECT_ITEM, false, (byte)0, (short)0);

    }
    

    public static void install(byte[] bArray, short bOffset, byte bLength){
        /*bArray - the array containing installation parameters
        bOffset - the starting offset in bArray
        bLength - the length in bytes of the parameter data in bArray The maximum value of bLength is 127. */
        Example applet = new Example();
        applet.register();
        //return helloMenuItem;
    }

    public void process(APDU arg0) throws ISOException {
		if (selectingApplet())
			return;
	}

    public void processToolkit(byte event) throws ToolkitException{
        EnvelopeHandler envHdlr = EnvelopeHandler.getTheHandler();

        if (event == EVENT_MENU_SELECTION) {
			byte selectedItemId = envHdlr.getItemIdentifier();
			if (selectedItemId == helloMenuItem) {
			    showHello();
			}
		}

    }

    private void showHello() {
		ProactiveHandler proHdlr = ProactiveHandler.getTheHandler();
		proHdlr.initDisplayText((byte)0, DCS_8_BIT_DATA, afterPushed, (short)0, 
				(short)(afterPushed.length));
		proHdlr.send();
		return;
	}
}

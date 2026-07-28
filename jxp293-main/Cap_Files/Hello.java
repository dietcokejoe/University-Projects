import javacard.framework.*;
import sim.toolkit.*;

public class Hello extends Applet implements ToolkitInterface, ToolkitConstants {
    private byte helloMenuItem;
    static byte[] beforePushed = new byte[] { 'H' , 'e' , 'l' , 'l' , 'o' };
    static byte[] afterPushed = new byte[] { 'W' , 'o' , 'r' , 'l' , 'd' };
    
    /* this is the constructor */
    private Hello(){
        ToolkitRegistry reg = ToolkitRegistry.getEntry();

        // initialise the Item with the text on the button and recieve the item identifier
        helloMenuItem = reg.initMenuEntry(beforePushed, (short)0, (short)beforePushed.length, PRO_CMD_SELECT_ITEM, false, (byte)0, (short)0);
    }

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        /*bArray - the array containing installation parameters
        bOffset - the starting offset in bArray
        bLength - the length in bytes of the parameter data in bArray The maximum value of bLength is 127. */
        Hello applet = new Hello();
        applet.register();
    }

    public void process(APDU arg0) throws ISOException {
		if (selectingApplet())
			return;
	}


    public void processToolkit(byte event) throws ToolkitException {
        EnvelopeHandler envHdlr = EnvelopeHandler.getTheHandler();

    
        //if the event is a button being pressed
        if (event == EVENT_MENU_SELECTION) {
            //Returns the item identifier byte value from the first Item Identifier TLV element in the current Envelope data field.
			byte selectedItemId = envHdlr.getItemIdentifier();

            //if the button pressed is this applet
			if (selectedItemId == helloMenuItem) {
				showHello();
			}
		}

    }

    private void showHello() {
		ProactiveHandler proHdlr = ProactiveHandler.getTheHandler();

        //builds a Display Text Proactive command
		proHdlr.initDisplayText((byte)0, DCS_8_BIT_DATA, afterPushed, (short)0, 
				(short)(afterPushed.length));
        //sends the command
		proHdlr.send();
		return;
	}
}

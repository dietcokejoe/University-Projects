import javacard.framework.*;
import sim.toolkit.*;

//public class Hello extends Applet implements ToolkitInterface, ToolkitConstants {
public class Input extends Applet implements ToolkitInterface, ToolkitConstants {
    public byte helloMenuItem;
    static byte[] beforePushed =  new byte[] { 'I' , 'n' , 'p' , 'u' , 't' };
    static byte[] afterPushed = new byte[] { 'W' , 'o' , 'r' , 'l' , 'd' };
    private byte[] textGInput = new byte[] { 'I' , 'n' , 'p' , 'u' , 't', 't', 't' };
    private Input(){
        ToolkitRegistry reg = ToolkitRegistry.getEntry();
        helloMenuItem = reg.initMenuEntry(beforePushed, (short)0, (short)beforePushed.length, PRO_CMD_SELECT_ITEM, false, (byte)0, (short)0);

    }
    

    public static void install(byte[] bArray, short bOffset, byte bLength){
        Input applet = new Input();
        applet.register();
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
        ProactiveResponseHandler rspHdlr;
            proHdlr.init(PRO_CMD_DISPLAY_TEXT, (byte) 0x00, DEV_ID_DISPLAY);

            byte[] message = new byte[] {'I', 'n', 'p', 'u', 't', ':', ' '};

            // GetInput asking the users name
            proHdlr.initGetInput((byte)0x01, DCS_8_BIT_DATA,textGInput,(byte)0x00,(short)textGInput.length,(short)0x0001,(short)0x0002);
            proHdlr.send();
            // display the entered text
            //rspHdlr.copyTextString(textDText,(short)0x0000);
            //proHdlr.initDisplayText((byte)0x00,DCS_8_BIT_DATA, textDText,(short)0x0000,(short) textDText.length);
            //proHdlr.send();
	}
}

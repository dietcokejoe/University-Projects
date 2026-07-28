import javacard.framework.*;
import sim.toolkit.*;

//public class Hello extends Applet implements ToolkitInterface, ToolkitConstants {
public class PlayTone extends Applet implements ToolkitInterface, ToolkitConstants {
    public byte toneMenuItem;
    static byte[] beforePushed =  new byte[] { 'P' , 'l' , 'a' , 'y' , ' ','T', 'o', 'n', 'e' };
    static byte toneDuration = (byte)0x06;
    
    private PlayTone(){
        ToolkitRegistry reg = ToolkitRegistry.getEntry();
        toneMenuItem = reg.initMenuEntry(beforePushed, (short)0, (short)beforePushed.length, PRO_CMD_SELECT_ITEM, false, (byte)0, (short)0);

    }
    

    public static void install(byte[] bArray, short bOffset, byte bLength){
        PlayTone applet = new PlayTone();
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
			if (selectedItemId == toneMenuItem) {
			    playTone();
			}
		}

    }

    private void playTone() {
		ProactiveHandler proHdlr = ProactiveHandler.getTheHandler();
		proHdlr.init(PRO_CMD_PLAY_TONE, (byte) 0x00, DEV_ID_DISPLAY);
        proHdlr.appendTLV(TAG_TONE, toneDuration);
		proHdlr.send();
		return;
	}
}

import javacard.framework.*;
import sim.toolkit.*;


public class TestApplet extends Applet implements ToolkitInterface, ToolkitConstants{
    public byte testMenuItem;
    static byte[] beforePushed = new byte[] { 'H' , 'e' , 'l' , 'l' , 'o' };
    static byte[] afterPushed = new byte[] { 'H' , 'e' , 'l' , 'l' , 'o' , ' ', 'A', 'p', 'p', 'l', 'e', 't', '!'};
    
    private TestApplet(){
        ToolkitRegistry reg = ToolkitRegistry.getEntry();
        testMenuItem = reg.initMenuEntry(beforePushed, (short)0, (short)beforePushed.length, PRO_CMD_SELECT_ITEM, false, (byte)0, (short)0);
    }
    

    public static void install(byte[] bArray, short bOffset, byte bLength) {
        /*bArray - the array containing installation parameters
        bOffset - the starting offset in bArray
        bLength - the length in bytes of the parameter data in bArray The maximum value of bLength is 127. */
        TestApplet applet = new TestApplet();
        applet.register();
        //return testMenuItem;
    }

    public void process(APDU arg0) throws ISOException {
		if (selectingApplet())
			return;
	}
    public void processToolkit(byte event){
        EnvelopeHandler envHdlr = EnvelopeHandler.getTheHandler();

        if (event == EVENT_MENU_SELECTION) {
			byte selectedItemId = envHdlr.getItemIdentifier();

			if (selectedItemId == testMenuItem) {
			    showTest();
			}
		}

    }

    private void showTest() {

		ProactiveHandler proHdlr = ProactiveHandler.getTheHandler();
		proHdlr.initDisplayText((byte)0, DCS_8_BIT_DATA, afterPushed, (short)0, 
				(short)(afterPushed.length));
		proHdlr.send();
		return;
	}
}
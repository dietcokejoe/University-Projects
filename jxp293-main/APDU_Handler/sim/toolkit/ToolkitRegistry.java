package sim.toolkit;

import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

public class ToolkitRegistry{
    private static ToolkitRegistry instance = new ToolkitRegistry();

    private ToolkitRegistry() { }

    public static ToolkitRegistry getEntry() {
	    return instance;
    }
    /**
    * @param menuEntry
    * @param offset
    * @param length
    * @param nextAction
    * @param helpSupported
    * @param iconQualifier
    * @param iconIdentifier
    */
    public byte initMenuEntry(byte[] menuEntry, short offset, short length, byte nextAction, boolean helpSupported, byte iconQualifier, short iconIdentifier){
        //Add applet name to a list used in the ChangePageHandler
        AppletNames.addName(menuEntry);
        int lines = AppletNames.getLength();

        return (byte)(lines);
    }
}
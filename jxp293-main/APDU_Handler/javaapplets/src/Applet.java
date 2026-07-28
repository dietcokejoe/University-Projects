package javacard.framework;
import sim.toolkit.*;
public class Applet implements ToolkitInterface, ToolkitConstants{
    public Applet(){}
    public static void install(byte[] bArray, short bOffset, byte bLength){
        //return null;
    }
    public void register(){
        AppletManager.addApplet(this);
    }
    public void processToolkit(byte event){

    }
    public boolean selectingApplet(){
        return true;
    }
}
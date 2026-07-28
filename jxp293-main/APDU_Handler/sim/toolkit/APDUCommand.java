package sim.toolkit;
import java.util.ArrayList;
public class APDUCommand{
    
    private static byte[] apdu = {};
    private static byte[] Responseapdu = {};
    private static byte[] buffer = {};
    private static boolean response = false;
	private static int current = 0;
    public static void setAPDU(byte[] newapdu){
        apdu = newapdu;
    }
    public static byte[] getAPDU(){
        return apdu;
    }
    public static void setResponseAPDU(byte[] newResponseapdu){
        Responseapdu = newResponseapdu;
    }

    public static byte[] getResponseAPDU(){
        return Responseapdu;
    }
    public static void setbuffer(byte[] newbuffer){
        buffer = newbuffer;
    }
    public static byte[] getbuffer(){
        return buffer;
    }

    public static void setResponse(boolean newResponse){
        response = newResponse;
    }
    public static boolean getResponse(){
        return response;
    }


	public static int getCurrent(){
		return current;
	}
	public static void setCurrent(int newCurrent){
		current = newCurrent;
	}
}
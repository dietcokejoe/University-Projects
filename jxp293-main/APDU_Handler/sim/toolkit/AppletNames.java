package sim.toolkit;
import java.util.ArrayList;
public class AppletNames{
    private static ArrayList<byte[]> appletNames = new ArrayList<>();

    public static void addName(byte[] name){
        appletNames.add(name);
    }
    public static ArrayList<byte[]> getNames(){
        return appletNames;
    }
    public static void clearApplets(){
        appletNames.clear();
    }

    public static int getLength(){
        return appletNames.size();
    }
}
package javacard.framework;
import java.util.ArrayList;
import java.io.File;
import java.lang.reflect.Method;
import java.net.URLClassLoader;
import java.net.URL;

public class AppletManager{
	//set up the Applet array
    private static ArrayList<Applet> applets = new ArrayList<>();

	//add an applet to the list
    public static void addApplet(Applet applet){
        applets.add(applet);
    }

	//returns the list of applets
    public static ArrayList<Applet> getApplets(){
        return applets;
    }

	//Load the applets from the folder
    public static void loadApplets() throws Exception{
		//set up variables
        byte[] temp = new byte[1];
		File dir = new File("javaapplets");
		File[] directory = dir.listFiles();
		URL[] urls = {dir.toURI().toURL()};
		URLClassLoader loader = new URLClassLoader(urls);
		//loop through all the files in the directory
		if (directory != null){
			for (File child : directory){
				//if it is an applet class file
				if (!child.toString().equals("javaapplets/src") && !child.toString().equals("javaapplets/oldtest")){
					/*
					String className = child.getName().replace(".class", "");
					Class<?> applet = loader.loadClass(className);
					Method method = applet.getMethod("install",byte[].class, short.class, byte.class);
					method.invoke("install", temp, (short)0, (byte)0);
					*/
					//call the install method in the applet
					String className = child.getName().replace(".class", "");
					Class<?> applet = loader.loadClass(className);
					Method method = applet.getMethod("install",byte[].class, short.class, byte.class);
					method.invoke("install", temp, (short)0, (byte)0);
				}
			}
		}
    }
}
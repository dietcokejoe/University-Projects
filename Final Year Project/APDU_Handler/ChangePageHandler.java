import java.util.Arrays;

public class ChangePageHandler {

	//this should make a menu page based on the input
    // Singleton instance
    private static ChangePageHandler instance = new ChangePageHandler();
    // Stored TLV buffer
    private byte[] buffer;
    private short length;
    private ChangePageHandler() { }

    // Returns the singleton handler
    public static ChangePageHandler getTheHandler() {
	return instance;
    }

    /**
    * Builds a Display Text proactive command TLV.
    * @param qualifier Display qualifier (usually 0x00)
    * @param dcs Data Coding Scheme (0x04 = 8-bit, 0x08 = UCS2)
    * @param textBytes the text to display
    * @param offset start of text in array
    * @param textLen length of text
    */
    public void changePage(byte[] names[]) throws Exception{
	// TLV layout: Command Details (5) + Device IDs (4) + Text TLV (2 + textLen)

    short offset = (short)0;
    byte[] title = "Java Applets".getBytes("UTF-8");
    short titleLength = (short)title.length;
    byte[] back = "Back".getBytes("UTF-8");
    short backLength = (short)back.length;
    //byte[] button = "Example".getBytes("UTF-8");
    //short buttonLength = (short)button.length;
	int tlvSize = 5 + 4 + 2 + titleLength;
	for (int i = 0; i < names.length; i++){
		tlvSize += 3;
		tlvSize += names[i].length;
	}
	// + 2 + buttonLength + 1 + 2 + backLength + 1;
	buffer = new byte[tlvSize];//maybe dont need this +1 idk
	int idx = 0;

	// Command Details TLV
	buffer[idx++] = (byte)0x81;
	buffer[idx++] = 0x03;
	buffer[idx++] = 0x00;
	buffer[idx++] = 0x25;
	buffer[idx++] = 0x01;

	// Device IDs TLV
	buffer[idx++] = (byte)0x82;
	buffer[idx++] = 0x02;
	buffer[idx++] = (byte)0x81;
	buffer[idx++] = (byte)0x82;

	
	// Text String TLV

	buffer[idx++] = (byte)0x85;
	buffer[idx++] = (byte)(titleLength);
	System.arraycopy(title, offset, buffer, idx, titleLength); //title
    idx = idx + titleLength;

	// Text String TLV

	for (int i = 0; i < names.length; i++){
		buffer[idx++] = (byte)0x8F;
		buffer[idx++] = (byte)(names[i].length + 1);
		buffer[idx++] = (byte)(i+1);
    	System.arraycopy(names[i], offset, buffer, idx, names[i].length); //back
		idx = idx + names[i].length;
	}
	/*
    // Text String TLV
	buffer[idx++] = (byte)0x8F;
	buffer[idx++] = (byte)(backLength + 1);
	buffer[idx++] = (byte)0x01;
    System.arraycopy(back, offset, buffer, idx, backLength); //back
    idx = idx + backLength;
    // Text String TLV
	buffer[idx++] = (byte)0x8F;
	buffer[idx++] = (byte)(buttonLength + 1);
	buffer[idx++] = (byte)0x02;
    System.arraycopy(button, offset, buffer, idx, buttonLength); //run
	*/
	//for (int i = 0; i< textBytes.length; i++){
	//    System.out.println(textBytes[i] + " ");
	//}
	//System.out.println("offset" + offset);
	//System.out.println("textLen" + textLen);
	//for (int i = 0; i< buffer.length; i++){
	//    System.out.println(buffer[i] + " ");
	//}
	//System.out.println("idx" + idx);
	//System.arraycopy(textBytes, offset, buffer, idx, textLen);

	// Save total length
	length = (short) buffer.length;
    }

    // “Send” stores the TLV but does not communicate anywhere
    public void send() {
	// No-op: in a real SIM this would mark the command pending
    }

    // Access the TLV bytes for testing or sending to your virtual SIM
    public byte[] getBuffer() {
	return Arrays.copyOf(buffer, length);
    }

    public short getLength() {
	return length;
    }
}

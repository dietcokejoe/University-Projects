package sim.toolkit;

import java.util.Arrays;
import java.io.IOException;
import java.nio.file.*;
public class ProactiveHandler extends EditHandler {

    private static ProactiveHandler instance = new ProactiveHandler();
    private byte[] buffer;
    private short length;
    private ProactiveHandler() { }

    public static ProactiveHandler getTheHandler() {
	return instance;
    }

	//Intialises next proactive command with COmmand Details and Device identities TLV
	/**
    * @param type
    * @param qualifier
    * @param dstDevice
    */
	public void init(byte type, byte qualifier, byte dstDevice){
		//for 2 cases - display text and select item
		//we build the start of it
			int tlvSize = 9;
			buffer = new byte[tlvSize];
			int idx = 0;

			// Command Details TLV
			buffer[idx++] = (byte)0x81;
			buffer[idx++] = 0x03;
			buffer[idx++] = 0x01;
			buffer[idx++] = type;
			buffer[idx++] = qualifier;

			// Device IDs TLV
			buffer[idx++] = (byte)0x82;
			buffer[idx++] = 0x02;
			buffer[idx++] = (byte)0x81;
			buffer[idx++] = dstDevice;

			APDUCommand.setbuffer(buffer);
	}

	// “Send” stores the TLV but does not communicate anywhere
    public byte send() {
		
			byte[] buffer = APDUCommand.getbuffer();
	    	byte[] full = new byte[buffer.length + 2];
	    	full[0] = (byte)0xD0;
	    	full[1] = (byte) buffer.length;
	    	System.arraycopy(buffer, 0, full, 2, buffer.length);

			//write full to the text file
			/*
			if (APDUCommand.getResponse() == true){
				APDUCommand.setResponseAPDU(full);
				System.out.println("setting response");
			}
			else{
				APDUCommand.setAPDU(full);
				System.out.println("setting apdu");

			}
			*/
			APDUCommand.setAPDU(full);
			return 0;
		
    }
    /**
    * Builds a Display Text proactive command TLV.
    * @param qualifier Display qualifier (usually 0x00)
    * @param dcs Data Coding Scheme (0x04 = 8-bit, 0x08 = UCS2)
    * @param textBytes the text to display
    * @param offset start of text in array
    * @param textLen length of text
    */
    public void initDisplayText(byte qualifier, byte dcs, byte[] textBytes, short offset, short textLen) {
	// TLV layout: Command Details (5) + Device IDs (4) + Text TLV (2 + textLen) for each button
	System.out.println(textBytes);
	System.out.println("in display text");

	int tlvSize = 5 + 4 + 2 + textLen;
	buffer = new byte[tlvSize+ 1];
	int idx = 0;

	// Command Details TLV
	buffer[idx++] = (byte)0x81;
	buffer[idx++] = 0x03;
	buffer[idx++] = 0x01;
	buffer[idx++] = 0x21;
	buffer[idx++] = qualifier;

	// Device IDs TLV
	buffer[idx++] = (byte)0x82;
	buffer[idx++] = 0x02;
	buffer[idx++] = (byte)0x81;
	buffer[idx++] = (byte)0x82;

	// Text String TLV
	buffer[idx++] = (byte)0x8D;
	buffer[idx++] = (byte)(textLen + 1);
	buffer[idx++] = dcs;
	
	System.arraycopy(textBytes, offset, buffer, idx, textLen);

	// Save total length
	length = (short) buffer.length;
	APDUCommand.setbuffer(buffer);
    }

	/**
	* Builds a get Inkey Proactive command - Comprehension required flags set to 1
    * @param qualifier Display qualifier (usually 0x00)
    * @param dcs Data Coding Scheme (0x04 = 8-bit, 0x08 = UCS2)
    * @param buffer
    * @param offset 
    * @param length
    */
	public void initGetInkey (byte qualifier, byte dcs, byte[] buffer, short offset, short length){

	}
	/**
	* Initialise the building of a Get Input Proactive command - comprehension required flags
    * @param qualifier Get input command qualifier
    * @param dcs Data Coding Scheme (0x04 = 8-bit, 0x08 = UCS2)
    * @param buffer
    * @param offset 
    * @param length
	* 
	* @param minRespLength
	* @param maxRespLength
    */
	public void initGetInput(byte qualifier, byte dcs, byte[] textBytes, short offset, short length, short minRespLength, short maxRespLength){
		System.out.println("Getting input");
	int tlvSize = 5 + 4 + 2 + length + 4;
	buffer = new byte[tlvSize+ 1];
	int idx = 0;

	// Command Details TLV
	buffer[idx++] = (byte)0x81;
	buffer[idx++] = 0x03;
	buffer[idx++] = 0x01;
	buffer[idx++] = 0x23;
	buffer[idx++] = qualifier;

	// Device IDs TLV
	buffer[idx++] = (byte)0x82;
	buffer[idx++] = 0x02;
	buffer[idx++] = (byte)0x81;
	buffer[idx++] = (byte)0x82;

	// Text String TLV
	buffer[idx++] = (byte)0x8D;
	buffer[idx++] = (byte)(length + 1);
	buffer[idx++] = dcs;
	

	System.arraycopy(textBytes, offset, buffer, idx, length);
	idx = idx + length;

	buffer[idx++] = (byte) 0x91;
	buffer[idx++] = (byte) 0x02;
	buffer[idx++] = (byte) minRespLength;
	buffer[idx++] = (byte) maxRespLength;


	// Save total length
	length = (short) buffer.length;
	APDUCommand.setbuffer(buffer);
	}
	/**
	* Builds a close Channel proactive command without sending the command
	* 
	* @param bChannelIdentifier
    */
	public void initCloseChannel(byte bChannelIdentifier){

	}
	/**
	* @return size in bytes
	*/

    public short getCapacity(){
		return (short)0;
	}

    // Access the TLV bytes for testing or sending to your virtual SIM
    public byte[] getBuffer() {
	return Arrays.copyOf(buffer, length);
    }

    public short getLength() {
	return length;
    }

	
}

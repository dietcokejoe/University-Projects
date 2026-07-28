To run your applet in SIMurai follow these steps:

1. Compile the SIM Toolkit applet in the 'Compiling_Environment' folder using the command 'javac <YourApplet>.java

2.  Put that class file into the folder 'APDU_Handler/javaapplets'

3. Use the diff.patch file in the SIMurai swsim folder with the command 'git apply diff.patch' to apply my changes.

4. Run SIMurai like normal

5. Run APDUJServer using the command 'java APDUJServer'

6. Once emulated on a phone the SIM toolkit app should appear and show your applet in the menu.
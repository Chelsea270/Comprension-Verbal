package org.test.testComprensionVerbal.run;

import org.openxava.util.*;

/**
 * Execute this class to start the application.
 */

public class testComprensionVerbal {

	public static void main(String[] args) throws Exception {
		DBServer.start("testComprensionVerbal-db"); // To use your own database comment this line and configure src/main/webapp/META-INF/context.xml
		AppServer.run("testComprensionVerbal"); // Use AppServer.run("") to run in root context
	}

}

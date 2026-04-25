import org.apache.catalina.Context;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;

public class Main {
	//	public static void main(String[] args) throws Exception {
//		Tomcat tomcat = new Tomcat();
//
//		tomcat.setPort(8080);
//		tomcat.getConnector();
//
//		String webappDir = "src/main/webapp/";
//		tomcat.addWebapp("", new java.io.File(webappDir).getAbsolutePath());
//
//		tomcat.start();
//		tomcat.getServer().await();
//	}
	public static void main(String[] args) throws Exception {
		Tomcat tomcat = new Tomcat();
		int port = 9090;
		tomcat.setPort(port);

		tomcat.getConnector();

		String webDir = new File("src/main/webapp").getAbsolutePath();

		if (!new File(webDir).exists()) {
		}

		Context ctx = tomcat.addWebapp("", webDir);

		File additionWebInfClasses = new File("build/classes/java/main");
		if (additionWebInfClasses.exists()) {
			WebResourceRoot resources = new StandardRoot(ctx);
			resources.addPreResources(new DirResourceSet(resources, "/WEB-INF/classes",
					additionWebInfClasses.getAbsolutePath(), "/"));
			ctx.setResources(resources);
		} else {
		}

		tomcat.start();
		System.out.println("http://localhost:" + port);

		tomcat.getServer().await();
	}
}
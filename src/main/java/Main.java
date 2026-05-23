import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

public class Main {
    public static void main(String[]args) throws LifecycleException {
        System.out.println("Hello World!");
        Tomcat tomcat = new Tomcat();

        Context context = tomcat.addContext("",null);
        Tomcat.addServlet(context,"myHelloServlet",new HelloServlet());
        context.addServletMappingDecoded("/hello","myHelloServlet");

        tomcat.start();
        tomcat.getServer().await();
    }
}

import jakarta.servlet.http.HttpServlet;

public class HelloServlet extends HttpServlet {
    void service(){
        System.out.println("Hello from servlet");
    }
}

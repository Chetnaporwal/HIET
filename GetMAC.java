
import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.NetworkInterface;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
public class GetMAC extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        InetAddress inetAddress = InetAddress.getLocalHost();
        String ip = inetAddress.getHostAddress();
        NetworkInterface network=NetworkInterface.getByInetAddress(inetAddress);
        byte[] hw=network.getHardwareAddress();
        StringBuffer sb = new StringBuffer();
        for(int i=0;i<hw.length;i++)
            sb.append(String.format("%02X%s", hw[i], (i < hw.length - 1) ? "-" : ""));
        String mac = sb.toString();
        PrintWriter out = resp.getWriter();
        out.println("<pre>");
        out.println("IP address is - "+ip);
        out.println("MAC address is - "+mac);
        String latitude = req.getParameter("lat");
        String longitude = req.getParameter("long");
        out.println("latitute is - "+latitude);
        out.println("longitute is - "+longitude);
        
            }
   

}

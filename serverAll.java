import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDate;
import java.time.LocalTime;

public class serverAll {

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(7777);
        Socket s1 = ss.accept();

        DataInputStream ds1 = new DataInputStream(s1.getInputStream());
        DataOutputStream ds2 = new DataOutputStream(s1.getOutputStream());

        String msg;
        while (true) {
            msg = ds1.readUTF();

            if (msg.equalsIgnoreCase("HI")) {
                ds2.writeUTF("Hello");
            } else if (msg.equalsIgnoreCase("DATE")) {
                ds2.writeUTF(LocalDate.now().toString());
            } else if (msg.equalsIgnoreCase("TIME")) {
                ds2.writeUTF(LocalTime.now().toString());
            } else if (msg.equalsIgnoreCase("IP")) {
                ds2.writeUTF(InetAddress.getLocalHost().getHostAddress());
            } else if (msg.equalsIgnoreCase("UNKNOWN")) {
                ds2.writeUTF("Unknown address");
            } else if (msg.equalsIgnoreCase("EXIT")) {
                ds2.writeUTF("Server exiting");
                break;
            } else {
                ds2.writeUTF("Invalid request");
            }
        }

        ds1.close();
        ds2.close();
        s1.close();
        ss.close();
    }
}

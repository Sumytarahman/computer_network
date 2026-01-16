import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class clientAll {

    public static void main(String[] args) throws Exception {
        Socket s2 = new Socket("localhost", 7777);
        DataOutputStream ds2 = new DataOutputStream(s2.getOutputStream());
        DataInputStream ds1 = new DataInputStream(s2.getInputStream());
        Scanner sc = new Scanner(System.in);

        String msg;
        while (true) {
            System.out.print("Enter request (HI, DATE, TIME, IP, UNKNOWN, EXIT): ");
            msg = sc.nextLine();

            ds2.writeUTF(msg);                     // send input to server
            String reply = ds1.readUTF();          // receive output
            System.out.println("Server reply: " + reply);

            if (msg.equalsIgnoreCase("EXIT")) {
                break;
            }
        }

        ds2.close();
        ds1.close();
        s2.close();
        sc.close();
    }
}

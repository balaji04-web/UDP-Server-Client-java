import java.io.*;//6:20
import java.net.*;
public class UdpServer
{
public static void main(String args[])
{
try
{
DatagramSocket datagramSocket=new DatagramSocket();
String msg = "HI CLIENT";
InetAddress ip= InetAddress.getByName("localhost");
DatagramPacket datagramPacket = new DatagramPacket(msg.getBytes(),msg.length(),ip,5555);
datagramSocket.send(datagramPacket);
datagramSocket.close();
}
catch(Exception e)
{
System.out.println(e);
}
}
}
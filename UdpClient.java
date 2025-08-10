import java.io.*;
import java.net.*;
public class UdpClient
{
public static void main(String args[])
{
try
{
DatagramSocket datagramSocket=new DatagramSocket(5555);
byte buffer[] =new byte[1024];
DatagramPacket datagramPacket = new DatagramPacket(buffer,1024);
datagramSocket.receive(datagramPacket);
String msg = new String(datagramPacket.getData());
System.out.println(msg);
datagramSocket.close();
}
catch(Exception e)
{
System.out.println(e);
}
}
}
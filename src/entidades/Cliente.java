package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.sql.SQLOutput;

public class Cliente {
    public  void  enviar(String IP, int puerto, double n1, double n2,String op) throws Exception{
        //Crear el socket
        DatagramSocket socket=new DatagramSocket();
        InetAddress direccion=InetAddress.getByName(IP);

        //Enviar peticion
        String datos=n1+","+n2+","+op;
        byte[] bufferS=String.valueOf(datos).getBytes();
        DatagramPacket salida=new DatagramPacket(bufferS, bufferS.length,direccion,puerto);
        socket.send(salida);

        //Recibir respuesta
        byte[] bufferE=new byte[1024];
        DatagramPacket entrada=new DatagramPacket(bufferE, bufferE.length);
        socket.receive(entrada);

        String respuesta=new String(entrada.getData(),0,entrada.getLength());
        System.out.println("La respuesta es:" + respuesta);



        socket.close();
    }


}

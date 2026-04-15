package test;

import entidades.Cliente;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;


import java.util.Scanner;

public class TestCliente {
    static void main(String[] args) throws Exception{

        Cliente cliente = new Cliente();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la operacion:");
        System.out.println("Para sumar (+)");
        System.out.println("Para restar (-)");
        System.out.println("Para muiltiplicar (*)");
        System.out.println("Para dividir (/)");



        String operacion = scanner.next();
        if (!operacion.equals("+") && !operacion.equals("-") && !operacion.equals("*") && !operacion.equals("/")) {
            System.out.println("Operacion no valida");
            return;
        }

        System.out.println("Ingrese el primer numero:");
        double n1 = scanner.nextDouble();
        System.out.println("Ingrese el segundo numero:");
        double n2 = scanner.nextDouble();
        if (n2==0) {
            System.out.println("Ingrese otro número diferente a 0");
            return;
        }

        cliente.enviar("172.31.116.82", 5000, n1, n2, operacion);

    }

}

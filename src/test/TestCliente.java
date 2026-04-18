package test;

import entidades.Cliente;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

// CÓDIGO ANTERIOR
/*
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

        cliente.enviar("192.168.18.22", 5000, n1, n2, operacion);
    }
}
*/

// NUEVO CODIGO
public class TestCliente extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/calculadora.fxml"));
        Scene scene = new Scene(loader.load());

        stage.setTitle("Calculadora Cliente-Servidor");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
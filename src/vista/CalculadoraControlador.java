package vista;

import entidades.Cliente;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CalculadoraControlador {

    @FXML private TextField txtN1;
    @FXML private TextField txtN2;
    @FXML private Label lblresultado;

    private Cliente cliente = new Cliente();

    @FXML
    public void suma() {
        operar("+");
    }

    @FXML
    public void resta() {
        operar("-");
    }

    @FXML
    public void multiplicar() {
        operar("*");
    }

    @FXML
    public void dividir() {
        operar("/");
    }

    private void operar(String op) {
        try {
            double n1 = Double.parseDouble(txtN1.getText());
            double n2 = Double.parseDouble(txtN2.getText());

            if (op.equals("/") && n2 == 0) {
                lblresultado.setText("No dividir para 0");
                return;
            }

            String resultado = cliente.enviar("127.0.0.1", 5000, n1, n2, op);

            lblresultado.setText("Resultado: " + resultado);

        } catch (Exception e) {
            lblresultado.setText("Ingrese valores válidos");
        }
    }
}
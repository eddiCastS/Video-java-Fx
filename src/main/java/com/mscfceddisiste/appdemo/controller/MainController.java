package com.mscfceddisiste.appdemo.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label LBLesultado;

    @FXML
    private TextField tfNumero1;

    @FXML
    private TextField tfNumero2;

    @FXML
    void onsumar() { int resultado;
        resultado=Integer.parseInt(tfNumero1.getText())+Integer.parseInt(tfNumero2.getText());
        LBLesultado.setText(String.valueOf(resultado));

    }
}

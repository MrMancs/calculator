package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.awt.dnd.DragSource;
import java.net.URL;
import java.util.ResourceBundle;

public class CalculatorController implements Initializable {
    public static boolean isRunningTest = false;
    public static double testNum1;
    public static double testNum2;
    public static String testOperator;

    public ChoiceBox<String> operationChoiceBox;
    public TextField firstTextField;
    public TextField secondTextField;
    public Label resultLabel;


    public void handleCalculate(ActionEvent actionEvent) {
        if(!isRunningTest && (firstTextField.getText().isEmpty() || secondTextField.getText().isEmpty() || operationChoiceBox.getValue() == null)){
            resultLabel.setText("Tölts ki minden mezőt!");
        } else {
            try {
                Calculator muveletek = new Calculator();
                muveletek.setNum1(isRunningTest ? testNum1 : Double.parseDouble(firstTextField.getText()));
                muveletek.setNum2(isRunningTest ? testNum2 : Double.parseDouble(secondTextField.getText()));
                String operator = isRunningTest ? testOperator : operationChoiceBox.getValue();
                double eredmeny = 0;
                switch (operator){
                    case "+":
                        eredmeny = muveletek.sum();
                        break;
                    case "-":
                        eredmeny = muveletek.subtract();
                        break;
                    case "*":
                        eredmeny = muveletek.multiply();
                        break;
                    case "/":
                        if(muveletek.getNum2() != 0){
                            eredmeny = muveletek.divide();
                        }
                        break;
                }
                if(!isRunningTest && muveletek.getNum2() == 0 && operator.equals("/"))resultLabel.setText("0-val nem lehet osztani");
                else if (!isRunningTest) resultLabel.setText(String.valueOf(eredmeny));

            } catch (Exception e) {
                resultLabel.setText("Valami hiba történt!");
            }
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        operationChoiceBox.getItems().addAll("+", "-", "*", "/");
    }
}
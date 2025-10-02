package com.example.demo;

import com.sun.tools.javac.Main;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class CalculatorTest {
    @Before
    public void testBefore(){
        CalculatorController.isRunningTest = true;
    }

    @Test
    public void testSubtract(){
        CalculatorController controller = new CalculatorController();
        CalculatorController.testNum1 = 3.0;
        CalculatorController.testNum2 = 4.0;
        CalculatorController.testOperator = "-";
        controller.handleCalculate(null);
    }

    @Test
    public void testMultipy(){
        CalculatorController controller = new CalculatorController();
        CalculatorController.testNum1 = 3.0;
        CalculatorController.testNum2 = 4.0;
        CalculatorController.testOperator = "*";
        controller.handleCalculate(null);
    }

    @Test
    public void testDivide(){
        CalculatorController controller = new CalculatorController();
        CalculatorController.testNum1 = 3.0;
        CalculatorController.testNum2 = 4.0;
        CalculatorController.testOperator = "/";
        controller.handleCalculate(null);
    }

    @Test
    public void testDivideByZero(){
        CalculatorController controller = new CalculatorController();
        CalculatorController.testNum1 = 3.0;
        CalculatorController.testNum2 = 0.0;
        CalculatorController.testOperator = "/";
        controller.handleCalculate(null);
    }

    @Test
    public void testSum(){
        CalculatorController controller = new CalculatorController();
        CalculatorController.testNum1 = 3.0;
        CalculatorController.testNum2 = 4.0;
        CalculatorController.testOperator = "+";
        controller.handleCalculate(null);
    }

    @After
    public void testAfter(){
        CalculatorController.isRunningTest = false;
    }
}

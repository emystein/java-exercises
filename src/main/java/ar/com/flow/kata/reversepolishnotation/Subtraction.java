package ar.com.flow.kata.reversepolishnotation;

public class Subtraction implements Operation {
    @Override
    public Double execute(Double firstOperand, Double secondOperand) {
        return firstOperand - secondOperand;
    }
}

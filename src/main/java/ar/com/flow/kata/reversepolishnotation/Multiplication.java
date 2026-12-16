package ar.com.flow.kata.reversepolishnotation;

public class Multiplication implements Operation {
    @Override
    public Double execute(Double firstOperand, Double secondOperand) {
        return firstOperand * secondOperand;
    }
}

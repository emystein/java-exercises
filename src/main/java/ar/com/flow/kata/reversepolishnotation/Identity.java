package ar.com.flow.kata.reversepolishnotation;

public class Identity implements Operation {
    @Override
    public Double execute(Double firstOperand, Double secondOperand) {
        return firstOperand;
    }
}

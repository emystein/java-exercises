package ar.com.flow.kata.reversepolishnotation;

public class Division implements Operation {
    @Override
    public Double execute(Double firstOperand, Double secondOperand) {
        if (secondOperand == 0D) {
            throw new DivideByZeroException();
        }
        return firstOperand / secondOperand;
    }
}

package aud3.calculator;

public class UnknownOperatorException extends Throwable {
    public UnknownOperatorException(char operator) {
        super(String.format("This operator %c is not valid", operator));
    }
}

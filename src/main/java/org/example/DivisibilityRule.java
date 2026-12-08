package org.example;

public class DivisibilityRule implements AlertRule {
    private final int divisor;
    private String message;

    public DivisibilityRule(int divisor, String message) {
        this.divisor = divisor;
        this.message = message;
    }

    @Override
    public boolean isDivide(int number) {
        return number % this.divisor == 0;
    }

    @Override
    public String alert() {
        return this.message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

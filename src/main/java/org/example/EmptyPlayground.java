package org.example;

/**
 * This class is intentionally sparse to test command completion in edge cases.
 * Place cursor here to test: does command completion activate inside Javadoc?
 */
public class EmptyPlayground {

    // Place cursor on empty line below to test suggestions in empty method body:
    public void emptyMethod() {
        
    }

    public void methodWithString() {
        String text = "place cursor here to test command completion inside string literal";
        // Also test: place cursor inside the comment on this line
    }

    public static void main(String[] args) {
        // Test command completion in main method with minimal context
        // Try invoking .. here -- what commands are available?

        EmptyPlayground playground = new EmptyPlayground();
        playground.emptyMethod();
    }

    // Empty inner class -- test what generation options appear here
    static class InnerEmpty {

    }

    // Interface with no methods
    interface Callback {

    }

    // Class implementing empty interface
    static class Handler implements Callback {

    }
}

package utils;

import java.util.Stack;

public class SignValidator {

    public boolean isValid(String signos) {
        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < signos.length(); i++) {
            char c = signos.charAt(i);

            boolean open  = c == '(' || c == '[' || c == '{';
            boolean close = c == ')' || c == ']' || c == '}';

            if (open) {
                pila.push(c);
            } 
            else if (close) {

                if (pila.isEmpty()) {
                    return false;
                }

                char ultimo = pila.pop();

                boolean correctSyntax =
                        (ultimo == '(' && c == ')') ||
                        (ultimo == '{' && c == '}') ||
                        (ultimo == '[' && c == ']');

                if (!correctSyntax) {
                    return false;
                }
            }
        }

        return pila.isEmpty();
    }
}

package utils;

import java.util.Stack;

public class ExpressionEvaluator {

    public static double evaluate(String expression) {
        expression = expression.replaceAll("\\s+", "");

        Stack<Double> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        int i = 0;

        while (i < expression.length()) {
            char ch = expression.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                StringBuilder sb = new StringBuilder();

                while (i < expression.length() &&
                        (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    sb.append(expression.charAt(i++));
                }

                values.push(Double.parseDouble(sb.toString()));
                continue;
            }

            if (isOperator(ch)) {
                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(ch)) {
                    process(values, ops);
                }
                ops.push(ch);
            }

            i++;
        }

        while (!ops.isEmpty()) {
            process(values, ops);
        }

        return values.pop();
    }

    private static void process(Stack<Double> values, Stack<Character> ops) {
        double b = values.pop();
        double a = values.pop();
        char op = ops.pop();

        switch (op) {
            case '+': values.push(a + b); break;
            case '-': values.push(a - b); break;
            case '*': values.push(a * b); break;
            case '/': values.push(a / b); break;
            case '%': values.push(a % b); break;
        }
    }

    private static boolean isOperator(char c) {
        return "+-*/%".indexOf(c) != -1;
    }

    private static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        return 2;
    }
}
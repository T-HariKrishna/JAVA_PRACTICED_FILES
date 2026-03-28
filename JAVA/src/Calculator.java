import java.util.Stack;

public class Calculator {

    public static int evaluate(String exp) {
        Stack<Integer> values = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (ch == ' ')
                continue;

            if (Character.isDigit(ch)) {
                int val = 0;
                while (i < exp.length() && Character.isDigit(exp.charAt(i))) {
                    val = val * 10 + (exp.charAt(i) - '0');
                    i++;
                }
                i--;
                values.push(val);
            }

            else if (ch == '(') {
                ops.push(ch);
            }

            else if (ch == ')') {
                while (ops.peek() != '(') {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.pop();
            }

            else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(ch)) {
                    values.push(applyOp(ops.pop(), values.pop(), values.pop()));
                }
                ops.push(ch);
            }
        }

        while (!ops.isEmpty()) {
            values.push(applyOp(ops.pop(), values.pop(), values.pop()));
        }

        return values.pop();
    }

    public static int precedence(char op) {
        if (op == '+' || op == '-')
            return 1;
        if (op == '*' || op == '/')
            return 2;
        return 0;
    }

    public static int applyOp(char op, int b, int a) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return b == 0 ? 0 : a / b;
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(evaluate("6/2"));        // 3
        System.out.println(evaluate("10+20*3"));    // 70
        System.out.println(evaluate("(10+5)*2"));   // 30
        System.out.println(evaluate("100/0"));      // 0 (handled)
    }
}

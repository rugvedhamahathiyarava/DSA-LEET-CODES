class Solution {
    private int idx = 0;

    public boolean parseBoolExpr(String expression) {
        idx = 0;
        return parse(expression);
    }

    private boolean parse(String expr) {
        char ch = expr.charAt(idx);

        if (ch == 't') {
            idx++;
            return true;
        }
        if (ch == 'f') {
            idx++;
            return false;
        }

        // Operator: '!', '&', or '|' followed by '('
        char op = ch;
        idx += 2; // Skip operator and '('

        boolean result = parse(expr);

        while (expr.charAt(idx) == ',') {
            idx++; // Skip ','
            boolean next = parse(expr);
            if (op == '&') {
                result &= next;
            } else if (op == '|') {
                result |= next;
            }
        }

        idx++; // Skip ')'
        return op == '!' ? !result : result;
    }
}

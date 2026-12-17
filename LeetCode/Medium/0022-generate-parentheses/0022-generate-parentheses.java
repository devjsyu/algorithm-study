class Solution {
    public List<String> generateParenthesis(int n) {
        parentheses = new ArrayList<>();
        int a = 0; // notMatchedYet
        int b = n; // toBeMatched
        StringBuilder sb = new StringBuilder();

        backtracking(sb, a, b);
        return parentheses;    
    }

    private static List<String> parentheses;

    private void backtracking(StringBuilder sb, int a, int b) {
        if (a == 0 && b == 0) {
            String combination = sb.toString();
            parentheses.add(combination);
            return;
        }

        if (b > 0) {
            backtracking(sb.append('('), a + 1, b - 1);
            sb.deleteCharAt(sb.length() - 1);
        }

        if (a > 0) {
            backtracking(sb.append(')'), a - 1, b);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
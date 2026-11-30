

class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } else if (stack.isEmpty() || stack.pop() != c) {
                // Stack is empty (no matching open bracket) or top doesn't match
                return false;
            }
        }

        // Valid only if all opening brackets were closed
        return stack.isEmpty();
    }
}

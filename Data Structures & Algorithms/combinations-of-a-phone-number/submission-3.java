class Solution {
    private char[][] keypad = {
        {'a', 'b', 'c'}, 
        {'d', 'e', 'f'}, 
        {'g', 'h', 'i'}, 
        {'j', 'k', 'l'}, 
        {'m', 'n', 'o'}, 
        {'p', 'q', 'r', 's'}, 
        {'t', 'u', 'v'}, 
        {'w', 'x', 'y', 'z'}
    };
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits.length() == 0) {
            return result;
        }
        char[] buffer = new char[digits.length()];
        backtrack(digits, result, 0, buffer);
        return result;
    }
    private void backtrack(String digits, List<String> result, int index, char[] buffer) {
        if (index == digits.length()) {
            result.add(new String(buffer));
            return;
        }
        for (char c : keypad[digits.charAt(index) - '2']) {
            buffer[index] = c;
            backtrack(digits, result, index + 1, buffer);
        }
    }
}

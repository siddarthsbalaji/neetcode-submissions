public class Solution {
    private List<List<String>> res = new ArrayList<>();
    private List<String> part = new ArrayList<>();
    public List<List<String>> partition(String s) {
        dfs(0, 0, s);
        return res;
    }
    private void dfs(int start, int end, String s) {
        if (end >= s.length()) {
            if (end == start) {
                res.add(new ArrayList<>(part));
            }
            return;
        }
        if (isPali(s, start, end)) {
            part.add(s.substring(start, end + 1));
            dfs(end + 1, end + 1, s);
            part.remove(part.size() - 1);
        }
        dfs(start, end + 1, s);
    }
    private boolean isPali(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
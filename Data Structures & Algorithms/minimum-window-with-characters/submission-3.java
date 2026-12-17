class Solution {
    public String minWindow(String s, String t) {
        int start = 0, end = 0, min = Integer.MAX_VALUE, minStart = 0;
        HashMap<Character, Integer> tcount = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        for (char c : t.toCharArray()) {
            tcount.put(c, tcount.getOrDefault(c, 0) + 1);
        }

        int have = 0, need = tcount.size();

        while (end < s.length()) {
            char c = s.charAt(end);
            window.put(c, window.getOrDefault(c, 0) + 1);

            if (tcount.containsKey(c) && tcount.get(c).equals(window.get(c))) {
                have++;
            }

            while (have == need) {
                if (end - start + 1 < min) {
                    min = end - start + 1;
                    minStart = start;
                }
                char left = s.charAt(start);
                window.put(left, window.get(left) - 1);
                if (tcount.containsKey(left) && window.get(left) < tcount.get(left)) {
                    have--;
                }
                start++;
            }
            end++;
        }

        return min == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + min);
    }
}
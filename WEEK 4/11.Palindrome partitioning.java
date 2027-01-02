class Solution {
    public java.util.List<java.util.List<String>> partition(String s) {
        java.util.List<java.util.List<String>> result = new java.util.ArrayList<>();
        backtrack(0, s, new java.util.ArrayList<>(), result);
        return result;
    }

    private void backtrack(int start, String s, java.util.List<String> current, java.util.List<java.util.List<String>> result) {
        if (start == s.length()) {
            result.add(new java.util.ArrayList<>(current));
            return;
        }

        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                current.add(s.substring(start, end + 1));
                backtrack(end + 1, s, current, result);
                current.remove(current.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

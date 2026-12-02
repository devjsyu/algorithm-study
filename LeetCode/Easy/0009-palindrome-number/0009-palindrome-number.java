class Solution {
    public boolean isPalindrome(int x) {
        String string = String.valueOf(x);
        int length = string.length();
        int left = 0;
        int right = length - 1;

        while (left < right) {
            if (string.charAt(left) != string.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
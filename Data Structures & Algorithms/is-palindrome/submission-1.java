class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
                continue;
            }

            if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
                continue;
            }
            char left1 = Character.toLowerCase(s.charAt(left));
            char right1 = Character.toLowerCase(s.charAt(right));

            if(left1 != right1) {
                return false;
            }

            left++;
            right--;

            }  
        return true;
    }

}
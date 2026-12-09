class Solution {
    public boolean isPalindrome(int x) {
        int[] arr = String.valueOf(x)
                .chars()
                .map(c -> c - '0')
                .toArray();

        int lengthOfArray = arr.length;
        if (lengthOfArray == 1) {
            return true;
        } else {
            for (int i = 0; i < lengthOfArray - 1; i++) {
                int j = lengthOfArray - 1-i;

                if (arr[i] != arr[j]) {
                    return false;
                }
            }
            return true;
        }
    }
}
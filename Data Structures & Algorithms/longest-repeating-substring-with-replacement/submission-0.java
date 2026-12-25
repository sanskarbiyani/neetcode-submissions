class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> mp = new HashMap<>();
        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;

        for(int right = 0; right<s.length(); ++right){
            char rightChar = s.charAt(right);
            mp.put(rightChar, mp.getOrDefault(rightChar, 0) + 1);

            maxFreq = Math.max(maxFreq, mp.get(rightChar));

            while((right + 1 - left) - maxFreq > k){
                char leftChar = s.charAt(left);
                mp.put(leftChar, mp.getOrDefault(leftChar, 0) - 1);
                ++left;
            }

            maxLength = Math.max(maxLength, (right+1-left));
        }

        return maxLength;
    }
}

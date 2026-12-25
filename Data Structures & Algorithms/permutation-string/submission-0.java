class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();

        if(n2 < n1){
            return false;
        }

        Map<Character, Integer> mp = new HashMap<>();
        for(int i=0; i<n1; ++i){
            char ch = s1.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }

        Map<Character, Integer> mp2 = new HashMap<>();
        int left = 0;
        for(int right=0; right<n2; ++right){
            char ch = s2.charAt(right);
            mp2.put(ch, mp2.getOrDefault(ch, 0) + 1);

            if (right >= n1) {
                char ch1 = s2.charAt(left);
                mp2.put(ch1, mp2.get(ch1) - 1);
                if (mp2.get(ch1) == 0) {
                    mp2.remove(ch1);
                }
                left++;
            }

            if (mp.equals(mp2)) {
                return true;
            }
        }

        return false;
    }
}

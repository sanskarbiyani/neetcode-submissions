class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length())
            return "";

        Map<Character, Integer> mp = new HashMap<>();
        for(int i =0; i<t.length(); ++i){
            char ch = t.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }

        // System.out.print("Required: ");
        // System.out.println(mp);

        int minLength = Integer.MAX_VALUE;
        int left = 0; 
        int right;
        int minInd = left;
        Map<Character, Integer> freq = new HashMap<>();

        for(right = 0; right<s.length(); ++right){
            char ch = s.charAt(right);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);

            // System.out.print("\nFrequency: ");
            // System.out.println(freq);

            boolean match = conditionMatched(mp, freq);
            while(match && left <= right){
                // System.out.println("Found");
                int currLength = right-left+1;
                if(currLength < minLength){
                    minLength = currLength;
                    minInd = left;
                }
                
                char chRem = s.charAt(left);
                freq.put(chRem, freq.getOrDefault(chRem, 0) - 1);
                left++;
                if(mp.containsKey(chRem) && mp.get(chRem) > freq.get(chRem))
                    break;
            }
        }

        if(minLength == Integer.MAX_VALUE)
            return "";
        return s.substring(minInd, minInd+minLength);
    }

    private boolean conditionMatched(Map<Character, Integer> mp, Map<Character, Integer> freq){
        for (Map.Entry<Character, Integer> entry : mp.entrySet()) {
            if (freq.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }
        return true;
    }
}

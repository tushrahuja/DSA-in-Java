class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            freq[c - 'a']++;
        }

        Arrays.sort(freq);
        int d = 0;
        for(int i = 0; i < 26 - k; i++){
            d += freq[i];
        }
        
        return d;
    }
}
class Solution {
    public int characterReplacement(String s, int k) {

        int left = 0, maxFreq = 0, ans = 0;
        int freq[] = new int[128];

        for(int right = 0 ; right < s.length(); right++){
            // include right
            freq[s.charAt(right)]++;
            //Max freq
            maxFreq = Math.max(maxFreq, freq[s.charAt(right)]);

            // window is valid until 
            // windowsize - maxFreq <= k
            // while invalid
            while((right - left + 1) - maxFreq > k  ){
                freq[s.charAt(left)]--;
                left++;
            }

            ans = Math.max(ans,right - left + 1);


        }

        return ans;
        
    }
}
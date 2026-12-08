class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int[] need = new int[128];
        for(int i = 0; i<s1.length(); i++ ){
            need[s1.charAt(i)]++;
        }
        int left = 0, bestStart = 0, missing = s1.length();
        int bestLen = Integer.MAX_VALUE;

        for(int right = 0; right < s2.length(); right++){
           
           if(need[s2.charAt(right)] > 0){
            missing--;
           }
           need[s2.charAt(right)]--;

           while(left < s2.length() && missing == 0){
            if(right - left + 1 == s1.length()){
                return true;
            }
            
            need[s2.charAt(left)]++;
            if(need[s2.charAt(left)] > 0){
                missing++;
            }
            left++;

           }


        }

        return false;
        
    }
}
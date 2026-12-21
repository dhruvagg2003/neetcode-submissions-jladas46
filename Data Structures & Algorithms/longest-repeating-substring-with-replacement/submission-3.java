class Solution {
    public int characterReplacement(String s, int k) {
        int maxFreq=0,maxLen=0;
        HashMap<Character,Integer> map=new HashMap<>();
        int l=0;
        for(int r=0;r<s.length();r++){
            Character ch = s.charAt(r);
            map.put(ch,map.getOrDefault(ch,0)+1);
            maxFreq=Math.max(maxFreq,map.get(ch));
            while((r-l+1) - maxFreq > k){
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                if(map.get(s.charAt(l))<=0) map.remove(s.charAt(l));
                l++;
            }
            maxLen=Math.max(maxLen,r-l+1);
        }
        return maxLen;
    }
}

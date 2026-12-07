class Solution {
    public String longestCommonPrefix(String[] strs) {
        int minLength=Integer.MAX_VALUE;
        for(String str: strs){
            minLength = Math.min(minLength,str.length());
        }
        for(int i=0;i<minLength;i++){
            Character ch=strs[0].charAt(i);
            for(int j=1;j<strs.length;j++){
                if(ch != strs[j].charAt(i)){
                    return strs[0].substring(0,i);
                }
            }
        }
        return strs[0].substring(0,minLength);
    }
}
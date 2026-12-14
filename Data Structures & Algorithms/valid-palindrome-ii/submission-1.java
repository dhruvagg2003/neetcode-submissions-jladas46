class Solution {
    public boolean validPalindrome(String s) {
        s=s.trim().toLowerCase().replaceAll("[^a-z0-9]","");
        if(valid(s)) return true;
        for(int i=s.length()-1;i>=0;i--){
            StringBuilder sb = new StringBuilder(s);
            String t= sb.deleteCharAt(i).toString();
            if(valid(t)) return true;
        }
        return false;
    }
    private boolean valid(String s){
        s=s.trim().toLowerCase().replaceAll("[^a-z0-9]","");
        int i=0,j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
}
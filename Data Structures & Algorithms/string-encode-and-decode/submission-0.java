class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str: strs){
            int len=str.length();
            sb.append(len+"#");
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list=new ArrayList<>();
        int i=0,len=0;
        while(i<str.length()){
            int j=i;
            while(str.charAt(j)!='#'){
                j++;
            }
            len=Integer.parseInt(str.substring(i,j));
            int start=j+1, end=j+len+1;
            list.add(str.substring(start,end));
            i=end;
        }
        return list;
    }
}

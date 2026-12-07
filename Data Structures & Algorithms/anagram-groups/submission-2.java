class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map= new HashMap<>();
        
        for(String str:strs){
            List<String> list1 = new ArrayList<>();
            if(!map.containsKey(sortString(str))){
                map.put(sortString(str), new ArrayList<>());
            }
            List<String> list = map.get(sortString(str));
            list.add(str);
            map.put(sortString(str), list);
        }
        List<List<String>> fList = new ArrayList<>();
        for(List<String> l:map.values()) fList.add(l);
        return fList;
    }
    private static String sortString(String str){
        char[] arr = str.toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
}

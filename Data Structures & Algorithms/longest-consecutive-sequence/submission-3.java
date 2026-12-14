class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int result=0;
        for(int num:nums) set.add(num);
        for(int num:nums){
            int streak=0, curr=num;
            if(!set.contains(curr-1)){
                while(set.contains(curr)){
                    streak++;
                    curr++;
                }
                result=Math.max(result,streak);
            }
        }
        return result;
    }
}

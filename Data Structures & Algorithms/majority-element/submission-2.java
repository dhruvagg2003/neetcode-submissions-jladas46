class Solution {
    public int majorityElement(int[] nums) {
        // HashMap<Integer,Integer> map = new HashMap<>();
        // int maxFrequency=Integer.MIN_VALUE;
        // int result=-1;
        // for(int num:nums){
        //     map.put(num, map.getOrDefault(num,0)+1);
        //     if(map.get(num)>maxFrequency){
        //         result = num;
        //         maxFrequency=map.get(num);
        //     }
        // }
        // return result;
        int candidate=0,count=0;
        for(int num:nums){
            if(count==0){
                candidate=num;
            }
            if(candidate!=num){
                count--;
            }else{
                count++;
            }
        }
        return candidate;

    }
}
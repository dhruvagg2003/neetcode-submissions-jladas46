class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0,j=i+1,count=0;
        while(j<nums.length){
            if(nums[i]==nums[j]) j++;
            else{
                nums[++i]=nums[j];
                j++;
                count++;
            }
        }
        return count+1;
    }
}
class Solution {
    public int[] getConcatenation(int[] nums) {
        int n2 = nums.length*2;
        int[] arr = new int[n2];
        for(int i=0;i<n2;i++){
            arr[i]=nums[i % nums.length];
        }
        return arr;
    }
}
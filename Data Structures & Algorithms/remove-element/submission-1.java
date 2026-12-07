class Solution {
    public int removeElement(int[] nums, int val) {
        int l=0,r=nums.length-1;
        while(l<=r){
            if(nums[l]==val && nums[r]==val){
                r--;
            }else if(nums[l]==val){
                swap(nums,l,r);
                r--;
            }else if(nums[r]==val){
                r--;
            }else if(nums[l]!=val && nums[r]!=val){
                l++;
            }
        }
        return r+1;
    }
    private static void swap(int[] arr,int l, int r){
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;
    } 
}
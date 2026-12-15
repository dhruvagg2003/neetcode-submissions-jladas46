class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> flist=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            List<Integer> list=new ArrayList<>();
            int j=i+1,k=nums.length-1;
            while(j<k){
                int sum= nums[i]+nums[j]+nums[k];
                if(sum<0){
                    j++;
                }else if(sum>0){
                    k--;
                }else if(sum==0){
                    list=new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    // j++;
                    if(!flist.contains(list)) flist.add(list);
                    k--;
                }
            }
            
        }
        return flist;
    }
}

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> flist=new ArrayList<>();
        Arrays.sort(nums);
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<nums.length-3;i++){
            for(int j=i+1;j<nums.length-2;j++){
                int k=j+1,l=nums.length-1;
                
                while(k<l){
                    long sum= (long)nums[i]+nums[j]+nums[k]+nums[l];
                    if(sum<target){
                        k++;
                }else if(sum>target){
                        l--;
                }else{
                    list=new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    list.add(nums[l]);
                    k++;
                    l--;
                    if(!flist.contains(list)) flist.add(list);
                    }
                }
            }
        }
        return flist;
    }
}
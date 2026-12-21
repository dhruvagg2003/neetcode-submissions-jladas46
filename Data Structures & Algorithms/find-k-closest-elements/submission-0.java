class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> list=new ArrayList<>();
        int l=0,r=arr.length-1;
        while(r-l+1 > k){
            if(x-arr[l] <= arr[r]-x){
                r--;
            }else{
                l++;
            }
        }
        for(int i=l;i<=r;i++){
            list.add(arr[i]);
        }
        return list;
    }
}
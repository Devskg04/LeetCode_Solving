class Solution {
    public int removeElement(int[] nums, int val) {
        int count=0;
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==val){
                count++;
            }
            else{
                int temp=nums[k];
                nums[k]=nums[i];
                nums[i]=temp;
                k++;
            }
        }
        int ans=nums.length-count;
        return ans;
    }
}
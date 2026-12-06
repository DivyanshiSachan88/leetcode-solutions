class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        for(int j=0;j<k;j++){
                int update[]=nums.clone();
        for(int i=n-1;i>0;i--){
            if(nums[i]>nums[i-1]){
                update[i]++;
                
            }
            
        }
        for(int i=0;i<n-1;i++){
            if(nums[i]<=nums[i+1]){
                update[i]--;
            }
        }
            nums=update;

        
        }
        return nums;
    }
}
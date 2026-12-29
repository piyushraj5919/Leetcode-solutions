class Solution {
    public int findMin(int[] nums) {

        // Arrays.sort(nums);
        // return nums[0];

        /*
        int smallest = Integer.MAX_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] < smallest){
                smallest = nums[i];
            }
        }
        return smallest;
        */
        int low = 0;
        int high = nums.length-1;
        while(low < high){
            int mid = low + (high-low)/2;
            if(nums[mid] > nums[high]){
                low = mid+1;
            }
            else{
                high = mid;
            }
        }
        return nums[low];
        
    }
}
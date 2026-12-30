class Solution {
    public int pivotIndex(int[] nums) {

        if(nums.length == 1){
            return 0;
        }

        int rightsum[] = new int[nums.length];
        int leftsum[] = new int[nums.length];

        int right = 0;
        int left = 0;

        for( int i = nums.length-1; i >=0; i--){
            right = right + nums[i];
            rightsum[i] = right;
        }

        for(int i = 0; i < nums.length; i++){
            left = left + nums[i];
            leftsum[i] = left;
        }
        if(rightsum[1] == 0){
            return 0;
        }
        for(int i = 1; i < nums.length-1; i++){
            if(leftsum[i-1] == rightsum[i+1]){
                return i;
            }
        }
        if(leftsum[nums.length-2] == 0){
            return nums.length-1;
        }
        return -1;

        
    }
}
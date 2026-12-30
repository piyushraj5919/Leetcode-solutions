class Solution {
    public int thirdMax(int[] nums) {

        long largest = Long.MIN_VALUE;
        long second_largest = Long.MIN_VALUE;
        long third_largest = Long.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] > largest){
                third_largest = second_largest;
                second_largest = largest;
                largest = nums[i];
            }
            else if(nums[i] < largest && nums[i] > second_largest){
                third_largest = second_largest;
                second_largest = nums[i];
            }
            else if(nums[i] < second_largest && nums[i] > third_largest){
                third_largest = nums[i];
            }
        }  
        if(third_largest == Long.MIN_VALUE){
            return (int)largest;
        } 

        return (int) third_largest;    
    }
}
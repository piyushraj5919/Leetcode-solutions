class Solution {
    public int[] sortArrayByParityII(int[] nums) {

        int array[] = new int[nums.length];
        int i = 0;
        int j = 1;

        for(int k = 0 ; k < nums.length; k++){
            if(nums[k] % 2 == 0){
                array[i] = nums[k];
                i = i + 2;
            }
            else{
                array[j] = nums[k];
                j = j + 2; 
            }
        }
        return array;
        
    }
}

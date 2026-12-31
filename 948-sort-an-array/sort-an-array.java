class Solution {
    public int[] sortArray(int[] nums) {


        // Arrays.sort(nums);
        // return nums;
        
        
        int n = nums.length;
        built_max(nums, n);

        for(int i = n-1; i > 0; i--){
            int temp = nums[0];
            nums[0] = nums[i];
            nums[i] = temp;

            max_heapify(nums,i,0);
        }
        return nums;

    }

    void built_max(int [] nums,int n ){
        for(int i = n/2 - 1; i >= 0; i--){
            max_heapify(nums, n , i);
        }
    }
    void max_heapify(int[] nums,int n, int i){

        int largest = i;
        int left = 2*i + 1;
        int right = 2*i + 2;

        if(left < n && nums[left] > nums[largest]){
            largest = left;
        }

        if(right < n && nums[right] > nums[largest]){
            largest = right;
        }
        if(largest != i){
            int temp = nums[i];
            nums[i] = nums[largest];
            nums[largest] = temp;

            max_heapify(nums, n, largest);

        }


    }
    
}
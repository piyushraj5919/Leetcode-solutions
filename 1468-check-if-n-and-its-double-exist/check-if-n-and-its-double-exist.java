class Solution {
    public boolean checkIfExist(int[] arr) {

        Arrays.sort(arr);
        for(int i = 0; i < arr.length;i++){

            if(arr[i] < 0){
                int low = 0;
                int high = i-1;
                while(low <= high){
                    int mid = low + (high-low)/2;
                    if(arr[mid] == 2*arr[i]){
                        return true;
                    }
                    else if(arr[mid] > 2*arr[i]){
                        high = mid-1;
                    }
                    else{
                        low = mid + 1;
                    }
                }
            }
            else{
                int low = i+1;
                int high = arr.length-1;
                while(low <= high){
                    int mid = low + (high-low)/2;
                    if(arr[mid] == 2*arr[i]){
                        return true;
                    }
                    else if(arr[mid] > 2*arr[i]){
                        high = mid-1;
                    }
                    else{
                        low = mid + 1;
                    }          
                }
            }
        }
        return false;
        
    }
}
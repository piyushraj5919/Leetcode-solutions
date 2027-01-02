class Solution {
    public int[] plusOne(int[] digits) {

        ArrayList<Integer> list = new ArrayList<>();
        
        int carry = 1;

        for(int i = digits.length-1; i>= 0; i--){
            int sum = digits[i] + carry;

            if(sum > 9){
                carry = sum/10;
                list.add(sum % 10);
            }
            else{
                carry = 0;
                list.add(sum);
            }
        }
        if(carry == 1){
            list.add(1);
            
        }

        int arr[] = new int[list.size()];
        for(int i = 0; i < list.size();i++){
            arr[i] = list.get(list.size() - 1 - i);
        }

        return arr;
    }
}
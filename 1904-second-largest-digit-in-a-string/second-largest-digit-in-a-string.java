class Solution {
    public int secondHighest(String s) {

        int largest = -1;
        int second_largest = -1;

        for(int i = 0; i < s.length();i++){
            if(Character.isDigit(s.charAt(i))){

                int digit = s.charAt(i) - '0';

                if(digit > largest){
                    second_largest = largest;
                    largest = digit;
                }
                else if(digit > second_largest && digit < largest){
                    second_largest = digit;
                }  
            }
        }
        if(largest == second_largest){
            return -1;
        }

        return second_largest;
    }
}
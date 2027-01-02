class Solution {
    public int secondHighest(String s) {
        int secondMax = Integer.MIN_VALUE;
        int max = Integer.MIN_VALUE;
       
        for(char ch  : s.toCharArray()){
            if(ch >= '0'  && ch <= '9'){
                int digit  = ch - '0';
                if( digit  > max){
                    secondMax = max;
                    max = digit;
                }else if(digit < max && digit > secondMax){
                    secondMax = digit;
                }
            }

        }
         return secondMax == Integer.MIN_VALUE ? -1 : secondMax;
    }
}
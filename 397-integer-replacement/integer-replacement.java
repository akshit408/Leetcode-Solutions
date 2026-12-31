class Solution {
    public int integerReplacement(int num) {
        int c = 0;
        long n = num;
        while(n != 1){
            if(n % 2 == 0){
                n = n / 2;
                c++;
            }else{
               if(n != 3 && n % 4 == 3){
                n = n + 1;
                c++;
               }else{
                n = n - 1;
                c++;
               }
            }
        }
        return c;
    }
}
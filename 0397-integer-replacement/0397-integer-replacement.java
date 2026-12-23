class Solution {
    public int integerReplacement(long n) {
        int count =0;
        while (n > 1){
            if(n%2 == 0){
                n /=2;
            }
            else if(n%4 == 3 && n != 3){
                n=n+1;
            }
            else{
                n= n-1;
            }
            count++;
        }
        return count;
    }
}
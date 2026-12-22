class Solution {
    static int nthEvenFibonacci(int n) {
        // code here
        if(n==0||n==1)return 2;
        if(n==2)return 8;
        
        
        int sum = 4*nthEvenFibonacci(n-1)+nthEvenFibonacci(n-2);
        return sum;
    }
}
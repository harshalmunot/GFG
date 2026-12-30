class Solution {

    static int countWays(int n) {
        // add your code here
        return way(n);
    }
    public static int way(int n){
        if(n==1)return 1;
        if(n==2)return 2;
        if(n==3)return 4;
        return way(n-1)+way(n-2)+way(n-3);
    }
}

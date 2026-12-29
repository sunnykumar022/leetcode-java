class Solution {
    double solve(double x,long n){
        if(n==0) return 1.0;
        if(x==0) return 0.0;
        if(x==1) return 1.0;
        if(n==1) return x;
        if(n<0){
            
           return 1.0/solve(x,-n);
            
        }
        if(n%2==0){
            double ans=solve(x,n/2);
            return ans*ans;
        }
        else{
            double ans= solve(x,n/2);
            return ans*ans*x;
        }

    }
    public double myPow(double x, int n) {
        return solve(x,n);
    }
}
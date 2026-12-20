class Solution {
    public boolean validDigit(int n, int x) {
        boolean iscount=false;
        while(n>9){
            int num=n%10;
             n/=10;
            if(num==x){
                iscount=true;
            }
        }
        return iscount && n!=x;
    }
}
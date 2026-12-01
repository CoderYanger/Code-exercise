/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-04
 * Time: 18:21
 */
class Solution {
    //3622. 判断整除性
    public boolean checkDivisibility(int n) {
        int sum=0,mul=1,x=n;
        while(x>0){
            int t=x%10;
            sum+=t;
            mul*=t;
            x/=10;
        }
        return n%(sum+mul)==0;
    }
}

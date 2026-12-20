/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:43
 */
class Solution {
    //2778. 特殊元素平方和
    public int sumOfSquares(int[] nums) {
        int cnt=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(n%(i+1)==0) cnt+=nums[i]*nums[i];
        }
        return cnt;
    }
}
/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:36
 */
class Solution {
    //3550. 数位和等于下标的最小下标
    public int smallestIndex(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(i==sum(nums[i]))
                return i;
        }
        return -1;
    }
    //计算数位和
    private int sum(int x){
        int s=0;
        while(x!=0){
            int r=x%10;
            s+=r;
            x/=10;
        }
        return s;
    }
}
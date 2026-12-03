/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-04
 * Time: 18:22
 */
class Solution {
    //2091. 从数组中移除最大值和最小值
    public int minimumDeletions(int[] nums) {
        int n=nums.length;
        if(n<3) return n;
        //维护最值及其下标
        int mx=-0x3f3f3f3f,mxid=-1;
        int mn=0x3f3f3f3f,mnid=-1;
        for(int i=0;i<n;i++){
            if(nums[i]>mx){
                mx=nums[i];
                mxid=i;
            }
            if(nums[i]<mn){
                mn=nums[i];
                mnid=i;
            }
        }
        //分别计算出最值从左右端移除时的最少次数
        int leftmx=mxid+1,rightmx=n-mxid;
        int leftmn=mnid+1,rightmn=n-mnid;
        //特殊情况判断
        //①都从左端移除
        if(leftmn<rightmn&&leftmx<rightmx) return Math.max(leftmx,leftmn);
        //②都从右端移除
        if(leftmn>rightmn&&leftmx>rightmx) return Math.max(rightmx,rightmn);
        //③从两端移除
        return Math.min(leftmn,rightmn)+Math.min(leftmx,rightmx);
    }

    //2091. 从数组中移除最大值和最小值
    public int minimumDeletions(int[] nums) {
        int n=nums.length;
        if(n<3) return n;
        //维护最值及其下标
        int mx=-0x3f3f3f3f,mxid=-1;
        int mn=0x3f3f3f3f,mnid=-1;
        for(int i=0;i<n;i++){
            if(nums[i]>mx){
                mx=nums[i];
                mxid=i;
            }
            if(nums[i]<mn){
                mn=nums[i];
                mnid=i;
            }
        }
        int max=Math.max(mxid,mnid);
        int min=Math.min(mxid,mnid);
        //全从左侧删除
        int op1=max+1;
        //全从右侧删除
        int op2=n-min;
        //从两端删除
        int op3=min+1+n-max;
        return Math.min(Math.min(op1,op2),op3);
    }
    
}

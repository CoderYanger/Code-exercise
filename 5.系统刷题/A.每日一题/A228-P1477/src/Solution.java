/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-22
 * Time: 18:35
 */
class Solution {
    //1477. 找两个和为目标值且不重叠的子数组
    //解法一：前后缀分解
    public int minSumOfLengths(int[] arr, int target) {
        int n=arr.length;
        int sum=0;
        int left=n-1,right=n-1;
        //sufMin[i]：左端点≥i 的和为target的最短子数组长度
        //不存在子数组时，长度设为n+1
        int[] sufMin=new int[n];
        int minlen=n+1;
        //先从后往前遍历预处理
        for(left=n-1;left>0;left--){
            //进窗口
            sum+=arr[left];
            //出窗口
            while(sum>target){
                sum-=arr[right--];
            }
            //更新
            if(sum==target){
                //维护最短长度
                minlen=Math.min(minlen,right-left+1);
            }
            sufMin[left]=minlen;//保存
        }
        int ret=n+1;
        sum=0;
        left=0;
        //从前往后再遍历一遍
        for(right=0;right<n-1;right++){
            //进窗口
            sum+=arr[right];
            //出窗口
            while(sum>target){
                sum-=arr[left++];
            }
            //更新
            if(sum==target){
                ret=Math.min(ret,right-left+1+sufMin[right+1]);
            }
        }
        return ret>n?-1:ret;
    }

    //1477. 找两个和为目标值且不重叠的子数组
    //解法二：枚举右维护左
    public int minSumOfLengths(int[] arr, int target) {
        int n=arr.length;
        int sum=0;
        int ret=n+1;
        //preMin[i]：右端点<i 的和为target的最短子数组长度
        //不存在子数组时，长度设为n+1
        int[] preMin=new int[n+1];
        preMin[0]=n+1;
        int minlen=n+1;
        //从前往后再遍历一遍
        for(int left=0,right=0;right<n;right++){
            //进窗口
            sum+=arr[right];
            //出窗口
            while(sum>target){
                sum-=arr[left++];
            }
            //更新
            if(sum==target){
                //枚举第二个子数组的右端点为r，用滑动窗口算出此时第二个子数组的左端点为left
                //那么第一个子数组的右端点必须<left
                ret=Math.min(ret,preMin[left]+right-left+1);
                //维护遍历过的和为 target 的子数组的最短长度
                minlen=Math.min(minlen,right-left+1);
            }
            //保存此时的 minlen
            preMin[right+1]=minlen;
        }
        return ret>n?-1:ret;
    }
    
}
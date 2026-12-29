import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:45
 */
class Solution {
    //2089. 找出数组排序后的目标下标
    //解法一：二分查找
    public List<Integer> targetIndices(int[] nums, int target) {
        //二分查找最左端点模型
        int n=nums.length;
        List<Integer> ret=new ArrayList<>();
        Arrays.sort(nums);
        int left=0,right=n-1;
        while(left<right){
            int mid=left+(right-left)/2;
            if(nums[mid]<target) left=mid+1;
            else right=mid;
        }
        if(nums[left]!=target) return ret;
        while(left<n&&nums[left]==target) ret.add(left++);
        return ret;
    }

    //解法二：一次遍历
    public List<Integer> targetIndices(int[] nums, int target) {
        int less=0,equal=0;
        for(int x:nums){
            if(x<target) less++;
            else if(x==target) equal++;
        }
        List<Integer> ret=new ArrayList<>();
        for(int i=0;i<equal;i++) ret.add(less+i);
        return ret;
    }
    
}
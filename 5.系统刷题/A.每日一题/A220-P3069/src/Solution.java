/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-04
 * Time: 18:20
 */
class Solution {
    //3069. 将元素分配到两个数组中 I
    public int[] resultArray(int[] nums) {
        int n=nums.length;
        int[] arr1=new int[n];
        int[] arr2=new int[n];
        arr1[0]=nums[0];
        arr2[0]=nums[1];
        int index1=0,index2=0;
        for(int i=2;i<n;i++){
            if(arr1[index1]>arr2[index2]) arr1[++index1]=nums[i];
            else arr2[++index2]=nums[i];
        }
        for(int i=0;i<=index2;i++) arr1[++index1]=arr2[i];
        return arr1;
    }
}

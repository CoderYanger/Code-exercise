/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:44
 */
class Solution {
    //3551. 数位和排序需要的最小交换次数
    public int minSwaps(int[] nums) {
        int n=nums.length;
        int[][] a=new int[n][3];
        //计算每个数字的数位和，保存原值、原始下标
        for(int i=0;i<n;i++){
            int s=0;
            for(int x=nums[i];x>0;x/=10) s+=x%10;
            a[i][0]=s;
            a[i][1]=nums[i];
            a[i][2]=i;
        }
        //数位和升序，数位和相同则按数值升序
        Arrays.sort(a,(p,q)->p[0]!=q[0]?p[0]-q[0]:p[1]-q[1]);
        int cc=0;//置换环总个数，包括自环
        //遍历寻找所有置换环
        for(int[] t:a){
            int i=t[2];//取出原始下标
            if(i<0) continue;//-1标记已访问，跳过
            cc++;//找到一个全新的环
            while(i>=0){
                int nxt=a[i][2];//当前位置指向环的下一个位置
                a[i][2]=-1;//防止重复处理
                i=nxt;//跳到环的下一个节点继续循环
            }
        }
        //最小交换次数=总元素个数－置换环总数量（包括自环）
        return n-cc;
    }
}
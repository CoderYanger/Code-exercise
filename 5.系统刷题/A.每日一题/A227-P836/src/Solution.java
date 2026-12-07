/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-22
 * Time: 18:35
 */
class Solution {
    //836. 矩形重叠
    //写法一
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        return check(rec1[0],rec2[0],rec1[2],rec2[2])&&check(rec1[1],rec2[1],rec1[3],rec2[3]);
    }
    //判断是否相交
    private boolean check(int a1,int a2,int b1,int b2){
        //两区间交集左端点为max(a1,a2)，交集右端点为max(a1,a2)
        return Math.max(a1,a2)<Math.min(b1,b2);
    }

    //836. 矩形重叠
    //写法二
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        return check(rec1[0],rec2[0],rec1[2],rec2[2])&&check(rec1[1],rec2[1],rec1[3],rec2[3]);
    }
    //判断是否相交
    //参数：rec1左端点，rec2左端点，rec1右端点，rec2右端点
    private boolean check(int a1,int a2,int b1,int b2){
        //两区间交集左端点为max(a1,a2)，交集右端点为max(a1,a2)
        return b1>a2&&b2>a1;
    }
    
}

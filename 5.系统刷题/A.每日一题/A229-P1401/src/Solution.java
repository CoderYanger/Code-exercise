/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:34
 */
class Solution {
    //1401. 圆和矩形是否有重叠
    public boolean checkOverlap(int radius, int xCenter, int yCenter, int x1, int y1, int x2, int y2) {
        //找到在矩形中的到圆心（xCenter,yCenter）最近的点（x,y）
        int x=Math.max(x1,Math.min(xCenter,x2));
        int y=Math.max(y1,Math.min(yCenter,y2));
        //判断（x,y）是否在圆中
        return (x-xCenter)*(x-xCenter)+(y-yCenter)*(y-yCenter)<=radius*radius;
    }
}
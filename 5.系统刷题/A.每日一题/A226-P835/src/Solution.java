/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-21
 * Time: 21:52
 */
class Solution {
    //835. 图像重叠
    public int largestOverlap(int[][] img1, int[][] img2) {
        int n=img1.length;
        int ret=0;
        for(int dx=1-n;dx<n;dx++){
            for(int dy=1-n;dy<n;dy++){
                int cnt1=0;
                for(int i=Math.max(-dx,0);i<Math.min(n-dx,n);i++){
                    for(int j=Math.max(-dy,0);j<Math.min(n-dy,n);j++){
                        //两个数都是1，才能让cnt1增加1
                        cnt1+=img1[i][j]*img2[i+dx][j+dy];
                    }
                }
                ret=Math.max(ret,cnt1);
            }
        }
        return ret;
    }
}

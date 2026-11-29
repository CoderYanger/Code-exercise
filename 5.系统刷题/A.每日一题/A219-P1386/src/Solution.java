import java.util.HashMap;
import java.util.Map;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-04
 * Time: 18:18
 */
class Solution {
    //1386. 安排电影院座位
    //解法：模拟
    //未优化，超出内存限制
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        boolean[][] grid=new boolean[n][10];
        for(int[] r:reservedSeats)
            grid[r[0]-1][r[1]-1]=true;
        int cnt=0;
        for(int i=0;i<n;i++){
            boolean t1=true,t2=true,t3=true;
            //判断第一个固定位置是否可行，但凡有一个被占就不可行
            for(int j=1;j<5;j++) if(grid[i][j]){t1=false;break;}
            if(t1) cnt++;
            //直接判断第三个位置，避免重复
            for(int j=5;j<9;j++) if(grid[i][j]){t3=false;break;}
            if(t3) cnt++;
            if(!t1&&!t3){//如果第一个和第三个都不可行，再判断第二个位置
                for(int j=3;j<7;j++) if(grid[i][j]){t2=false;break;}
                if(t2) cnt++;
            }
        }
        return cnt;
    }

    //1386. 安排电影院座位
    //解法：模拟
    //哈希表优化
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer,boolean[]> hash=new HashMap<>();
        for(int[] r:reservedSeats){
            //没有这一行，就新建一个长度为 10 的 boolean 数组
            hash.computeIfAbsent(r[0]-1,_->new boolean[10]);
            hash.get(r[0]-1)[r[1]-1]=true;
        }
        //所有无预订的行，每行可以直接坐两组
        int cnt=(n-hash.size())*2;
        //遍历只有预订的行
        for(boolean[] grid:hash.values()){
            boolean t1=true,t2=true,t3=true;
            //判断第一个固定位置是否可行，但凡有一个被占就不可行
            for(int j=1;j<5;j++) if(grid[j]){t1=false;break;}
            if(t1) cnt++;
            //直接判断第三个位置，避免重复
            for(int j=5;j<9;j++) if(grid[j]){t3=false;break;}
            if(t3) cnt++;
            if(!t1&&!t3){//如果第一个和第三个都不可行，再判断第二个位置
                for(int j=3;j<7;j++) if(grid[j]){t2=false;break;}
                if(t2) cnt++;
            }
        }
        return cnt;
    }


    //1386. 安排电影院座位
    //解法：位运算
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        //key：行号，value：int掩码，记录该行哪些座位被占
        Map<Integer,Integer> hash=new HashMap<>();
        for(int[] r:reservedSeats){
            int row=r[0]-1;
            int col=r[1]-1;
            //如果hash里已经存过这一行，取出之前的mask
            //如果hash里没有这一行，返回0，代表这一行座位全是空的
            int mask=hash.getOrDefault(row,0);
            //把 col 对应的 bit 置为1
            mask|=(1<<col);//col必然不为0
            hash.put(row,mask);
        }
        //没有任何预订的行，每行直接放2组
        int cnt=(n-hash.size())*2;
        //三个区间掩码
        final int mask1=0b11110;//下标1，2，3，4
        final int mask2=0b1111000;//下标3，4，5，6
        final int mask3=0b111100000;//下标5，6，7，8
        for(int mask:hash.values()){
            boolean t1=(mask&mask1)==0;
            if(t1) cnt++;
            boolean t3=(mask&mask3)==0;
            if(t3) cnt++;
            //左右都不行，才检查中间t2
            if(!t1&!t3){
                boolean t2=(mask&mask2)==0;
                if(t2) cnt++;
            }
        }
        return cnt;
    }
}

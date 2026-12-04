/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-07
 * Time: 17:58
 */

import java.util.ArrayList;
import java.util.List;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    //2058. 找出临界点之间的最小和最大距离
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        //转成顺序表，方便获取上一个和下一个
        List<Integer> list=new ArrayList<>();
        ListNode cur=head;
        while(cur!=null){
            list.add(cur.val);
            cur=cur.next;
        }
        //存储临界点的下标，方便计算距离
        List<Integer> index=new ArrayList<>();
        for(int i=1;i<list.size()-1;i++){
            if(list.get(i)>list.get(i-1)&&list.get(i)>list.get(i+1)||list.get(i)<list.get(i-1)&&list.get(i)<list.get(i+1))
                index.add(i);
        }
        if(index.size()<2) return new int[]{-1,-1};
        //最大距离直接能得出，所以我们找最小距离
        int mx=index.get(index.size()-1)-index.get(0);
        int mn=0x3f3f3f3f;
        for(int i=1;i<index.size();i++){
            int t=index.get(i)-index.get(i-1);
            if(t<mn) mn=t;
        }
        return new int[]{mn,mx};
    }

    //2058. 找出临界点之间的最小和最大距离
    //优化
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        //第一个临界点位置：first，上一个临界点位置：pre
        int first=0,pre=-0x3f3f3f3f,mn=0x3f3f3f3f;
        ListNode a=head,b=head.next,c=head.next.next;
        for(int i=1;c!=null;i++){
            //判断临界点
            if(b.val>a.val&&b.val>c.val||b.val<a.val&&b.val<c.val){
                if(first==0) first=i;
                //及时更新最小距离
                mn=Math.min(mn,i-pre);
                //维护前一个临界点位置
                pre=i;
            }
            a=b;
            b=c;
            c=c.next;
        }
        //如果临界点少于 2 个
        if(first>=pre) return new int[]{-1,-1};
        return new int[]{mn,pre-first};
    }
    
}

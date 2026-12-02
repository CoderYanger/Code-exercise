import java.util.HashSet;
import java.util.Set;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-09-04
 * Time: 18:21
 */
class Solution {
    //3718. 缺失的最小倍数
    public int missingMultiple(int[] nums, int k) {
        Set<Integer> hash=new HashSet<>();
        for(int x:nums) hash.add(x);
        //枚举倍数
        for(int i=1;;i++)
            if(!hash.contains(k*i))
                return k*i;
    }
}

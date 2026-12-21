import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:43
 */
class Solution {
    //2913. 子数组不同元素数目的平方和 I
    public int sumCounts(List<Integer> nums) {
        int ret=0;
        for(int i=0;i<nums.size();i++){
            Set<Integer> hash=new HashSet<>();
            for(int j=i;j<nums.size();j++){
                hash.add(nums.get(j));
                ret+=hash.size()*hash.size();
            }
        }
        return ret;
    }
}
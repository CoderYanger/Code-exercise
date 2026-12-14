/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:38
 */
class Solution {
    //1614. 括号的最大嵌套深度
    public int maxDepth(String s) {
        int ret=0;
        int cnt=0;
        for(char c:s.toCharArray()){
            if(c=='(') cnt++;
            if(c==')') cnt--;
            ret=Math.max(ret,cnt);
        }
        return ret;
    }
}
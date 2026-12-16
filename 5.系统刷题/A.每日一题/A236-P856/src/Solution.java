/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:40
 */
class Solution {
    //856. 括号的分数
    public int scoreOfParentheses(String S) {
        char[] s=S.toCharArray();
        int d=0;
        int ret=0;
        for(int i=0;i<s.length;i++){
            if(s[i]=='(') d++;
            else{
                d--;
                //计算最里面的()对整体的最终贡献
                if(s[i-1]=='(') ret+=1<<d;
            }
        }
        return ret;
    }
}

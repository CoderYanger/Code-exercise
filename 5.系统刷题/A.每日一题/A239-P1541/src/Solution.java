/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:42
 */
class Solution {
    //1541. 平衡括号字符串的最少插入次数
    public int minInsertions(String ss) {
        char[] s=ss.toCharArray();
        int n=s.length;
        int left=0;
        int ret=0;
        for(int i=0;i<n;i++){
            if(s[i]=='(') left++;
            else{
                if(left>0) left--;//左右括号配对
                else ret++;//右括号太多了，补一个左括号
                //必须连续两个），判断s[i+1]是否是）
                if(i+1<n&&s[i+1]==')') i++;//跳过下一个
                else ret++;//补一个右括号
            }
        }
        //左括号太多了，补上缺失的右括号
        return ret+left*2;
    }
}

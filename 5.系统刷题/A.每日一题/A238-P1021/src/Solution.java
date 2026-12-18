/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:41
 */
class Solution {
    //1021. 删除最外层的括号
    public String removeOuterParentheses(String ss) {
        StringBuffer cur=new StringBuffer();
        char[] s=ss.toCharArray();
        int cnt=0;
        for(char c:s){
            if(c=='('){
                cnt++;
                if(cnt-1!=0) cur.append(c);
            }else{
                cnt--;
                if(cnt!=0) cur.append(c);
            }
        }
        return cur.toString();
    }
}

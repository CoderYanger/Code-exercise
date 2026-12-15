/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:39
 */
class Solution {
    //678. 有效的括号字符串
    public boolean checkValidString(String s) {
        int mn=0;//未匹配的左括号的个数的最小值
        int mx=0;//未匹配的左括号的个数的最大值
        for(char ch:s.toCharArray()){
            if(ch=='('){
                mn++;
                mx++;
            }else if(ch==')'){
                mn--;
                mx--;
                //右括号太多了
                if(mx<0) return false;
            }else{//"*"
                mn--;//"*"改成右括号
                mx++;//"*"改成左括号
            }
            //未匹配的左括号的个数不能为负数
            mn=Math.max(mn,0);
        }
        //最终未匹配的左括号的个数为0
        return mn==0;
    }
}
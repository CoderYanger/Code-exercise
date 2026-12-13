import java.util.Deque;
import java.util.LinkedList;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:37
 */
class Solution {
    //1190. 反转每对括号间的子串
    //解法一：栈
    public String reverseParentheses(String s) {
        Deque<String> stack=new LinkedList<>();
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            if(c=='('){
                //左括号：把当前暂存字符串压栈，清空sb准备存括号内的内容
                stack.push(sb.toString());
                sb.setLength(0);
            }else if(c==')'){
                //右括号：反转当前括号内字符串，和栈顶拼接
                sb.reverse();
                sb.insert(0,stack.pop());
            }else{
                //普通字母，直接追加
                sb.append(c);
            }
        }
        return sb.toString();
    }

    //解法二：递归
    private int i=0;
    public String reverseParentheses(String S) {
        char[] s=S.toCharArray();
        return f(s).toString();
    }
    private StringBuilder f(char[] s){
        StringBuilder ret=new StringBuilder();
        while(i<s.length){
            char ch=s[i];
            i++;
            //归
            if(ch==')') return ret.reverse();
            //递
            if(ch=='(') ret.append(f(s));
                //字母
            else ret.append(ch);
        }
        return ret;
    }
}
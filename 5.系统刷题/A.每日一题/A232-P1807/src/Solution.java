import java.util.HashMap;
import java.util.List;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:37
 */
class Solution {
    //1807. 替换字符串中的括号内容
    public String evaluate(String s, List<List<String>> knowledge) {
        HashMap<String,String> hash=new HashMap<>();
        for(List<String> kv:knowledge){
            hash.put(kv.get(0),kv.get(1));
        }
        StringBuilder ret=new StringBuilder();
        int n=s.length();
        int left=-1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            //记录左括号位置
            if(ch=='(') left=i;
                //替换左右括号之间的子串
            else if(ch==')'){
                String t=s.substring(left+1,i);
                t=hash.getOrDefault(t,"?");
                ret.append(t);
                left=-1;
                //ch 不再左右括号之间
            }else if(left<0) ret.append(ch);
        }
        return ret.toString();
    }
}
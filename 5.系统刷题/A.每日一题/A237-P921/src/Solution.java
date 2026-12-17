/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:40
 */
class Solution {
    //921. 使括号有效的最少添加
    public int minAddToMakeValid(String s) {
        int cnt=0,ret=0;
        for(char c:s.toCharArray()){
            if(c=='(') cnt++;
            else{
                if(cnt==0){
                    ret++;
                }else cnt--;
            }
        }
        return ret+cnt;
    }
}
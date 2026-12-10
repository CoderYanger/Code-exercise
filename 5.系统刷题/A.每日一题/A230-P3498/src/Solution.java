/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-01
 * Time: 22:35
 */
class Solution {
    //3498. 字符串的反转度
    public int reverseDegree(String s) {
        int ret=0;
        for(int i=0;i<s.length();i++){
            ret+=(97-s.charAt(i)+26)*(i+1);
        }
        return ret;
    }
}
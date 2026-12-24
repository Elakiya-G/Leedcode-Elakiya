// Last updated: 12/24/2026, 9:54:00 AM
class Solution {
    public boolean rotateString(String s, String goal) {
     if(s.length()!=goal.length()){
        return false;
     }   
     String str = s + s;
     return str.contains(goal);
    }
}
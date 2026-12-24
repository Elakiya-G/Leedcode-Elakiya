// Last updated: 12/24/2026, 9:48:47 AM
class Solution {
    public int minRotations(String s) {
        int rotations = 0;
        int current =0;
        for(int i=0;i<s.length();i++){
            int target = s.charAt(i)-'0';
            int clockwise = Math.abs(target-current);
            int counterClockwise = 10-clockwise;
            rotations +=Math.min(clockwise,counterClockwise);
            current=target;
        }
        return rotations;
    }
}
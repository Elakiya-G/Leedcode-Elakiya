// Last updated: 12/24/2026, 9:48:56 AM
class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        int startSeconds = timeToSeconds(startTime);
        int endSeconds = timeToSeconds(endTime);
        return endSeconds - startSeconds;
    }
    private int timeToSeconds(String time){
        String[] parts = time.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        int seconds = Integer.parseInt(parts[2]);
        return (hours*3600)+(minutes*60)+seconds;
    }
}
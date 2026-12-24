// Last updated: 12/24/2026, 9:49:50 AM
class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int maxFreq = 0;
        for(int freq : map.values()){
            maxFreq = Math.max(maxFreq,freq);
        }
        int ans = 0;
        for(int freq : map.values()){
            if(freq == maxFreq){
                ans += freq;
            }
        }
        return ans;
    }
}
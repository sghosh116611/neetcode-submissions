class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int count = 0, max = 0;

        for(int num : nums){
            set.add(num);
        }

        for(int num : nums){
            count = 1;
            if(set.contains(num + 1)) continue;
            else{
                while(set.contains(num  - 1)){
                    set.remove(num);
                    num = num - 1;
                    count++;
                }
            }
            max = Math.max(max,count);
        }

        return max;
    }
}

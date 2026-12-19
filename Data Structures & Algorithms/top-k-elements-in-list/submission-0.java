class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freq = new HashMap<>();
        List<Integer>[] bucket = new List[nums.length + 1];
        int[] result = new int[k];
        int idx = 0;

        for(int i = 0; i < bucket.length; i++){
            bucket[i] = new ArrayList<>();
        }

        for(int i = 0; i < nums.length; i++){
            freq.put(nums[i],freq.getOrDefault(nums[i],0) + 1);
        }

        for(Map.Entry<Integer,Integer> entry : freq.entrySet()){
            int fre = entry.getValue();
            int num = entry.getKey();

            bucket[fre].add(num);
        }

        for (int i = bucket.length - 1; i > 0 && idx < k; i--) {
            for (int n : bucket[i]) {
                result[idx++] = n;
                if (idx == k) {
                    return result;
                }
            }
        }

        return result;
    }
}

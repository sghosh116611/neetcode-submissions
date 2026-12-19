class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];

        int[] result = new int[n];

        prefix[0] = nums[0];
        suffix[n - 1] = nums[n - 1];

        for(int i = 1; i < n; i++){
            prefix[i] = nums[i] * prefix[i - 1];
        }

        for(int i = n - 2; i >= 0; i--){
            suffix[i] = nums[i] * suffix[i + 1];
        }

        for(int i = 0; i < n; i++){
            int pre = 1,suf = 1;

            if(i - 1 >= 0){
                pre = prefix[i - 1];
            }
            if(i + 1 <= n - 1)
                suf = suffix[i + 1];

            result[i] = pre * suf;
        }

        return result;
    }
}  

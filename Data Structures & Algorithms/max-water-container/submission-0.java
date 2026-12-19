class Solution {
    public int maxArea(int[] heights) {
        int left = 0, right = heights.length - 1, area = Integer.MIN_VALUE;
        while(left < right) {
            area = Math.max(area, Math.min(heights[left],heights[right]) * (right - left));
            if(heights[left] < heights[right]) {
                left++;
            } else right--;
        }
        return area;
    }
}

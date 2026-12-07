class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n - 1;
        int maxWater = Integer.MIN_VALUE;
        
        while(left < right){
            int leftHeight = height[left];
            int rightHeight = height[right];

            int water = (right - left) * Math.min(leftHeight, rightHeight);

            maxWater = Math.max(maxWater, water);

            if(leftHeight > rightHeight){
                right--;
            } else{
                left++;
            }
        }
        return maxWater;
    }
}
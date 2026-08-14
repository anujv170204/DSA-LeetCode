class Solution {
    public int[][] generateMatrix(int n) {
        int top = 0;
        int bottom = n-1;
        int left = 0;
        int right = n-1;

        int[][] nums = new int[n][n];
        int val = 1;
        while(top <= bottom && left <= right){
            if(left <= right){
                for(int i = left; i <= right; i++){
                    nums[top][i] = val++;
                }
            }
            top++;
            if(top <= bottom){
                for(int i = top; i <= bottom; i++){
                    nums[i][right] = val++;
                }
            }
            right--;

            if(right >= left){
                for(int i = right; i >= left; i--){
                    nums[bottom][i] = val++;
                }
            }
            bottom--;

            if(bottom >= top){
                for(int i = bottom; i >= top; i--){
                    nums[i][left] = val++;
                }
            }
            left++;
        }
        return nums;
    }
}
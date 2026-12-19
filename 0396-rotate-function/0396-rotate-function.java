class Solution {
    public int maxRotateFunction(int[] nums) {
        long cur = 0, ans = 0, sum = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            ans += (long) i * nums[i];
            sum += nums[i];
        }
        cur = ans;
        for (int k = 1; k < n; k++) {
            cur = cur + sum - (long) n * nums[n - k];
            ans = Math.max(ans, cur);
        }
        return (int) ans;
    }
}

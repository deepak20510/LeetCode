class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[1000001];
        for (int i = 0; i < nums.length; ++i) {
            pos[nums[i]] = i;
        }
        for (int[] op : operations) {
            int from = op[0];
            int to = op[1];
            int idx = pos[from];
            nums[idx] = to;
            pos[to] = idx;
        }
        return nums;
    }
}
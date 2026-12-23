class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // Sort the array and set a result list
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        // Start iterating the nums
        for (int i = 0; i < nums.length; i++) {

            // Get the leftmost and rightmost values 
            int left = nums[i + 1];
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                }
                left++;
                right--;

                while (nums[left] == nums[left + 1] && left < right) {
                    left++;
                }

                while (nums[right] == nums[right - 1] && left < right) {
                    right++;
                }
            }
        }
    return result;
    }
}

/*
 * 3Sum
 * Pattern: sort + fixed anchor + two pointers
 * Insight: fix nums[i], then the problem becomes Two Sum on the sorted rest.
 *          Move left if sum < 0, right if sum > 0. Skip repeat values to avoid duplicate triplets.
 * Time: O(n^2)   
 * Space: O(1)
 */
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums); // sorting lets two pointers work and puts dupes next to each other
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            // skip a repeat anchor; i > 0 guards nums[i - 1]
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    // skip values just used so the same triplet isn't added twice
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;  // too small: move to a bigger value
                } else {
                    right--; // too big: move to a smaller value
                }
            }
        }
        return result;
    }
}
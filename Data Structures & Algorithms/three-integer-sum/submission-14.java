class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // Sort the array
        Arrays.sort(nums);

        // The list with the triplets with sum of 0
        List<List<Integer>> result = new ArrayList<>();

        // Edge case
        if (nums.length == 0 && nums == null) {
            return null;
        }

        // Iterate through the nums
        for (int i = 0; i < nums.length; i++) {
            // Skip the repeat
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Left and right pointers
            int left = i + 1;
            int right = nums.length - 1;

            
            while (left < right) {
                // Add the sum through all pointers
                int sum = nums[i] + nums[left] + nums[right];

                // If the sum is 0 then add the triples to the result and move the pointers
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    // If the next left the same as preivous one then increase left;
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    // Same thing but for right
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                    // If the sum is small increase left
                } else if (sum < 0) {
                    left++;
                } else {
                    // Too big then decrease right
                    right--;
                }
            }
        }
        // Result the result
        return result;
    }
}

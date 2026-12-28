/*
 * Two Sum
 * Pattern: HashMap of value -> index (one pass, "find the complement")
 * Insight: for each number, the partner it needs is target - num.
 *          Check whether that partner was already seen, then record the current number.
 * Time: O(n)   Space: O(n), the map can hold up to n numbers
 */
class Solution {
    public int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return new int[0]; // null checked first so nums.length can't crash
        }

        Map<Integer, Integer> map = new HashMap<>(); // value -> index of earlier numbers

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i]; // the partner nums[i] needs

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i}; // earlier index, current index
            }
            map.put(nums[i], i); // record after checking, so it can't match itself
        }
        return new int[0]; // no pair found
    }
}
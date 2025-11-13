class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> mapComplements = new HashMap<>();
        for (int i = 0; i <= nums.length; i++) {
            int complement = target - nums[i];
            if (mapComplements.containsKey(complement)) {
                return new int[] {mapComplements.get(complement), i};
            }

            mapComplements.put(nums[i], i);
        }
        return new int[] {0, 1};
    }
}
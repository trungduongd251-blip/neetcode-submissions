class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer,Integer> numbers = new HashMap<>();

        for(int i =0; i<nums.length;i++)
            {
                int num = target - nums[i];
                if(numbers.containsKey(num)){return new int[]{numbers.get(num),i};}

                numbers.put(nums[i],i);
            }
        return new int[]{};
    }
}

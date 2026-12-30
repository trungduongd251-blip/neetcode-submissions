class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
        ArrayList<List<Integer>> result = new ArrayList<List<Integer>>();

        
        for(int i=0; i< nums.length-2;i++)
            {
                int l = i+1;
                int r = nums.length - 1;
                while( l < r)
                    {
                        int sum = nums[l] +nums[r];

                        if(sum < -nums[i])
                            {l++;}
                        else if(sum > -nums[i])
                            {r--;}
                        else if( sum == -nums[i])
                            {
                                List<Integer> list = List.of(nums[i],nums[r],nums[l]);
                                if(result.contains(list))    
                                    {
                                        l++;r--;
                                        continue;
                                    }
                                else
                                    {
                                        result.add(list);
                                        l++;r--;
                                    }
                            }
                    }
            }

        return result;
    }
}

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        
        int l =0;
        int r = numbers.length -1;

        for(int i=0; i<numbers.length;i++)
            {
                if(numbers[r]+numbers[l] > target)
                    {
                        r--;
                    }
                else if(numbers[r]+numbers[l] < target)
                    {
                        l++;
                    }
                else{break;}                
            }
        
        return new int[]{l+1,r+1};

    }
}

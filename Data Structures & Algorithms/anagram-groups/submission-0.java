class Solution {
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        HashMap <String,List<String>> freq = new HashMap<>();
        


        for(String word: strs)
            {
                char[] letters = word.toCharArray();
                Arrays.sort(letters);
                String key = new String(letters);

                if(!freq.containsKey(key))
                    {
                        freq.put(key,new ArrayList());

                    }
                freq.get(key).add(word);


            }
        return new ArrayList<>(freq.values());
    }
}

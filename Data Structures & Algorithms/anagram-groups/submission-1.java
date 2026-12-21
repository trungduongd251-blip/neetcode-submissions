class Solution {
    public List<List<String>> groupAnagrams(String[] strs) 
        {
            HashMap<String,List<String>> group = new HashMap<>();
            
            for(int i=0; i<strs.length;i++)
                {
                    char[] chars = strs[i].toCharArray();
                    Arrays.sort(chars);
                    String key = new String(chars);

                    group.putIfAbsent(key, new ArrayList<>());
                    group.get(key).add(strs[i]);
                }
            
          List<List<String>> result = new ArrayList<>();
        for (List<String> anagramGroup : group.values()) 
            {
                result.add(anagramGroup);
            }
        return result;
        }
}

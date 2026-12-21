class Solution {
    public boolean isPalindrome(String s) {
        char[] arr = s.toLowerCase().replaceAll("[^A-Za-z0-9]","").toCharArray();
        ArrayList<Character> list = new ArrayList<Character>(arr.length);
        for(Character c : arr)
            {
                list.add(c);              
            }
        Collections.reverse(list);
        StringBuilder sb = new StringBuilder(list.size());

        for (char c : list) 
        {
            sb.append(c);
        }

        String result = sb.toString();
        String clean = s.toLowerCase().replaceAll("[^A-Za-z0-9]","");
        if(result.equals(clean)){return true;}

        return false;
    }
}

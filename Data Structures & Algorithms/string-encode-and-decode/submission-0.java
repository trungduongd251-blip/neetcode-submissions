class Solution {

    public String encode(List<String> strs) 
        {
            String encoded_string = new String();
            HashMap<Integer,String> encrypt = new HashMap<>();
            for(int i= 0; i<strs.size();i++)
                {
                    String first = strs.get(i);
                    int num = strs.get(i).length();
                    first = Integer.toString(num) + "#" + strs.get(i);
                    encrypt.put(i,first);
                }
            
            for(int i =0; i<encrypt.size();i++)
                {
                    encoded_string = encoded_string + encrypt.get(i);
                }

            return encoded_string;
        }

    public List<String> decode(String str) 
        {
            String decoded_string;
            List<String> string = new ArrayList<>();
            
            
            if(str.isEmpty()){return string;}
            
            int i=0;
            
            while(Character.isDigit(str.charAt(i)))
                {
                    i++;
                }

            int length = Integer.parseInt(str.substring(0, i));
            
            String piece = str.substring(i+1,i+1+length);
            String rest = str.substring(i+1+length);

            string.add(piece);
            string.addAll(decode(rest));

            return string;
        }
}

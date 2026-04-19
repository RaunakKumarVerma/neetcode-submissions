class Solution {
    public boolean isAnagram(String s, String t) {

        HashMap <Character, Integer> temp  = new HashMap();
        char[] ch = s.toCharArray();
        char[] ch2 = t.toCharArray();

        // if (Arrays.sort(ch)==Arrays.sort(ch2))
        // {
        //     return true;
        // }
        // return false;



        if (s.length() == t.length()){
        for(char x : ch){
           temp.put(x,temp.getOrDefault(x,0)+1);
        }
        for(char y : ch2){
            if (!temp.containsKey(y)){
                return false;
            }
            int count = temp.get(y);
            if(count == 1){
                temp.remove(y);
            }
            else{
                temp.put(y,temp.get(y) -1 );
            }
        } 
        

            if (temp.isEmpty()){
                return true;
            }
            

        }
        return false;




        

    }
}

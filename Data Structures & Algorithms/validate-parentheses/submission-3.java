class Solution {
    public boolean isValid(String s) {

        char[] c = s.toCharArray();
        Stack<Character> temp= new Stack();
        if  (c.length % 2 != 0){
            return false;
        }

        for(char i : c ){
            

            if (i =='(' || i=='{' || i=='['){
                temp.push(i);

            }
            else 
            {
                if (temp.isEmpty()){
                    return false;
                }
                else if (i == ')' && temp.peek() =='(' || i== '}' && temp.peek() =='{' || i == ']' && temp.peek() =='[')
            {
                
                    temp.pop();
                }
                else{
                    return false;
                }
            }

        }
        
        if (temp.isEmpty()){
            return true;
        }
        return false;
        
    }
}

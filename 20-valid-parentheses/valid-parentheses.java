class Solution {
    public boolean isValid(String s) {

        Stack<Character> stck = new Stack<>();

        for(int i = 0 ; i<s.length();i++){

            char c =  s.charAt(i);
            if((c=='}' || c==']' || c == ')') && stck.isEmpty()){
                return false;

            }
            if( c == '(' || c == '[' || c == '{' ){
                stck.add(c);
            }
            if(c == ')'){
              char c1 =  stck.pop();
              if(c1 != '('){
                return false;
              }
            }

             if(c == '}'){
              char c1 =  stck.pop();
              if(c1 != '{'){
                return false;
              }
            }

             if(c == ']'){
              char c1 =  stck.pop();
              if(c1 != '['){
                return false;
              }
            }
        }

        if(!stck.isEmpty()){
            return false;
        }

        return true;
    }
}
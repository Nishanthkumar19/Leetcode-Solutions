class Solution {
    public boolean isValid(String s) {
        Deque<Character>ch=new ArrayDeque<>();
        for(final char c:s.toCharArray()){
            if(c=='('){
                ch.push(')');
            }
            else if(c=='{'){
                ch.push('}');
            }
            else if(c=='['){
                ch.push(']');
            }
            else if(ch.isEmpty() || ch.pop()!=c){
                return false;
            }
            
        }
        return ch.isEmpty();

    }
}
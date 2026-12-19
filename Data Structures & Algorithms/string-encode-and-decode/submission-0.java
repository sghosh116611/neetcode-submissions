class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for(String str : strs){
            int length = str.length();
            result.append(length).append("#").append(str);
        }

        return result.toString();

    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        String length = "";
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            
            if(ch == '#'){
                int intLength = Integer.parseInt(length);
                result.add(str.substring(i + 1, i + intLength + 1));
                length = "";
                i += intLength;
            }else{
                length += ch;
            }
        }
        return result;
    }
}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();
        for(String s : strs){
            String sortedString = s.chars()
                                  .sorted() 
                                  .mapToObj(c -> String.valueOf((char) c)) 
                                  .collect(Collectors.joining());
            if(map.containsKey(sortedString)){
                List<String> list =  map.get(sortedString);
                list.add(s);
                map.put(sortedString,list);
            }else{
                List<String> list = new ArrayList<>();
                list.add(s);
                map.put(sortedString,list);
            }
        }

        for(Map.Entry<String,List<String>> entry : map.entrySet()){
            List<String> values = entry.getValue();
            result.add(values);
        }

        return result;
    }
}

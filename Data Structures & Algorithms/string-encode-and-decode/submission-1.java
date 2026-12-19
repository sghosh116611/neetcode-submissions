class Solution {

    public String encode(List<String> strs) {
        String res = "";
        for(String str: strs) {
            int size = str.length();
            res += String.valueOf(size) + '#' + str;
        }
        return res;
    }

    public List<String> decode(String str) {
        int idx = 0;
        List<String> result = new ArrayList<>();

        while (idx < str.length()) {
            int delimiter = str.indexOf('#', idx);
            int size = Integer.parseInt(
                str.substring(idx, delimiter)
            );
            idx = delimiter + 1;
            String decoded = str.substring(idx, idx + size);
            result.add(decoded);
            idx += size;
        }
        return result;
    }
}

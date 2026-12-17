class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }
        Map <Character, Integer> map = new HashMap<>();

        for (Character currChar : s.toCharArray()){
            if (map.get(currChar) == null){
                map.put(currChar, 1);
            } else {
                map.put(currChar, map.get(currChar)+1);
            }
        }

        for (Character currChar : t.toCharArray()) {

            if (map.get(currChar) == null || map.get(currChar) == 0) {
                return false;
            } else {
                map.put(currChar, map.get(currChar) - 1);
            }
        }    
        return true;
    }
}
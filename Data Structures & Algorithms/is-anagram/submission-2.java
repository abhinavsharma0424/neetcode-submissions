class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> frequency = new HashMap<>();
        for(int i=0; i<s.length();i++){
            frequency.put(s.charAt(i), frequency.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<t.length();i++){
            int fre=frequency.getOrDefault(t.charAt(i),0);
            if(fre ==0) return false;
            if(fre == 1){
                frequency.remove(t.charAt(i));
            }
            else
            frequency.put(t.charAt(i), fre-1);
        }
        return frequency.isEmpty();
    }
}

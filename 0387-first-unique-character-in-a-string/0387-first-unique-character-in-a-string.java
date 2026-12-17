class Solution {
    public int firstUniqChar(String s) {
        Set<Character> unique = new LinkedHashSet<>();
        Set<Character> seen = new HashSet<>();
        
        for (char c : s.toCharArray()) {
            if (seen.contains(c)) {
                unique.remove(c);
            } else {
                seen.add(c);
                unique.add(c);
            }
        }
        
        if (unique.isEmpty()) {
            return -1;
        }
        
        
        char firstUnique = unique.iterator().next();
        return s.indexOf(firstUnique);
    }
}

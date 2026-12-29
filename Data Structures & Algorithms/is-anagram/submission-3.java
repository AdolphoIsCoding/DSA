/*
 * Valid Anagram
 * Pattern: HashMap frequency count
 * Insight: anagrams have the same count of every character. Count both, then compare.
 * Time: O(n)   Space: O(n)
 */
class Solution {
    public boolean isAnagram(String s, String t) {
        // different lengths can't be anagrams
        if(s.length() != t.length()) {return false;}

        // A map that tells us the frequency of each character on both strings
        Map<Character, Integer> frequencyS = new HashMap<>();
        Map<Character, Integer> frequencyT = new HashMap<>();

        // Walk both strings together (same length)
        for(int i = 0; i < s.length(); i++) {
            // count s's char: current count (0 if new) + 1
            frequencyS.put(s.charAt(i), frequencyS.getOrDefault(s.charAt(i), 0) + 1);
            // Same for t
            frequencyT.put(t.charAt(i), frequencyT.getOrDefault(t.charAt(i), 0) + 1);
        }
        // true if theyre the same with same frequency of each character
        return frequencyS.equals(frequencyT);
    }
}

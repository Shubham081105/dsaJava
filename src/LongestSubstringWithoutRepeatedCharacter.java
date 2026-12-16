import java.util.*;
public class LongestSubstringWithoutRepeatedCharacter {
    /*In this solution we use a hashset to check if a character is present in our longest
    substring so while traversing the string if a character is stored in hashset means its
    violating the rule so we remove each character by traversing the j pointer until the character
    at i pointer is removed and then we add it to set so it is the current valid substring
    and also while traversing each character we find maxLength using formula maxLength=Math.max(maxLength,i-j+1)
    and just return it after traversal
    Time Complexity:O(N)
    Space Complexity:O(N)
    We can reduce space complexity to O(1) by using the array which can be stored to ocuurence
    of each character
    */
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set=new HashSet<>();
        int j=0,maxLength=0;
        for(int i=0;i<s.length();i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(j++));
            }
            set.add(s.charAt(i));
            maxLength=Math.max(maxLength,i-j+1);
        }
        return maxLength;
    }
}

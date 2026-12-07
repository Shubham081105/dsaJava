import java.util.Arrays;

public class ValidAnagram {
    /*In this solution we create a array of length 26
    which is going to keep count of letters first we check if two string are
    of same length if yes then we traverse any one string first here we traverse
    s from which we take each character find its value here we try to give value to each character
    as A->0,B->1,.... by using formula {c-'a'} which gives integer value and at that value
    we increase the count by 1 after traversing string s we move to string t now we do the same procedure
    we traverse each character find the value using above formula but we decrement the value by 1
    so we know there is a value in this string to balance the value in earlier string or extra value than
    earlier string after this we check the entire count array and see whether the value at index
    is 0 if no then we get to know one of the string had a letter extra or less then we return false
    if not then after traversing entire countarray we return true
    Time Complexity:O(N) where is s.length or t.length
    Space complexity:O(1) as the input increase the size of count array remains same so space complexity is constant
    * */
    public boolean isAnagram1(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int[] countArr=new int[26];
        for(char c:s.toCharArray()){
            countArr[c-'a']++;
        }
        for(char c:t.toCharArray()){
            countArr[c-'a']--;
        }
        for(int i=0;i<26;i++){
            if(countArr[i]!=0){
                return false;
            }
        }
        return true;
    }
    /*In this solution we check if two string have equal length
     if yes then we create two character array of each string and sort them using in
     built java function so now both string are sorted so if they are anagram means contain
     same frequency of words then the sorted of both string should match if not then they are not anagram and we send
     the output as false else true
     Time Complexity:O(NLogN)
     Space Complexity:O(N)
    */
    public boolean isAnagram2(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char[] sArray= s.toCharArray();
        char[] tArray=t.toCharArray();
        Arrays.sort(sArray);
        Arrays.sort(tArray);
        for(int i=0;i<sArray.length;i++){
            if(sArray[i]!=tArray[i]){
                return false;
            }
        }
        return true;
    }
}

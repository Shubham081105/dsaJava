public class ValidPalindrome {
    /*In this approach we try to clean the input
    * string by performing some and using two pointer technique after removing the
    * noise from string one pointer at start and one at last an we keep on checking
    * if both pointer point to same character if no then return false else after iteration we return true
    * Time Complexity:O(N) as the in built function have to traverse entire string to perform operation
    * Space Complexity:O(1)*/
    public boolean isPalindrome(String s) {
        s=s.strip();
        s= s.replaceAll("[^a-zA-Z0-9]+", "");
        s=s.toLowerCase();
        int i=0,j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}

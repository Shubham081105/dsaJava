public class PermutationInString {
    /*In this solution we use fixed window algorithm to find if permutation exist
    we first build a array 'arr' to store the s1 character occurences count then we iterate
    each letter in s2 but before that we have create same array for s2 as well but we cant keep
    on building it forever so we just create it once for first substring then from next substring we just
    remove the occurence of the last element we iterated and add the i+s1.length()-1 element
    so it makes it the occurence array of substring of s2 which is of length s1 and we compare it with
    arr we created to check permuation and return boolean
    Time Complexity:O(N)
    Space Complexity:O(1)
    */
    public boolean checkInclusion(String s1, String s2) {
        int[] arr=new int[26];
        for(int i=0;i<s1.length();i++){
            arr[s1.charAt(i)-'a']++;
        }
        int[] temp=new int[26];
        for(int i=0;i<=s2.length()-s1.length();i++){
            if(i==0){
                for(int j=i;j<i+s1.length();j++){
                    temp[s2.charAt(j)-'a']++;
                }
            }else{
                temp[s2.charAt(i+s1.length()-1)-'a']++;
            }
            if(permutationCheck(arr,temp)){
                return true;
            }
            temp[s2.charAt(i)-'a']--;
        }
        return false;
    }
    private boolean permutationCheck(int[] arr,int[] temp){
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=temp[i]){
                return false;
            }
        }
        return true;
    }
}

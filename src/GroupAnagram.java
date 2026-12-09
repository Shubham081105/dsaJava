import java.util.*;
public class GroupAnagram {
    /*In this solution we use hashmap to maintain the sorted key which maps to list od string
    * which are anagram for we iterate each string from given array convert the string into character array
    * and sort the array combine it into string and then check if that key is present in map if yes
    * we found the group to which string is anagram if not then it is one of kind and create
    * new entry for that key and create new list with that string as member in hashmap
    * after this we just add all the list of string from hashamp into nested answer list
    * and return it
    * Time Complexity:O(N*KLogK)
    * Space Complexity:O(N*k)*/
    public List<List<String>> groupAnagrams(String[] strs) {
//        HashMap<String,List<String>> map=new HashMap<>();
//        for(String s:strs){
//            char[] arr=s.toCharArray();
//            Arrays.sort(arr);
//            String key=new String(arr);
//            if(map.containsKey(key)){
//                map.get(key).add(s);
//            }else{
//                List<String> temp=new ArrayList<>();
//                temp.add(s);
//                map.put(key,temp);
//            }
//        }
//        List<List<String>> ans=new ArrayList<>();
//        for(List<String> list:map.values()){
//            ans.add(list);
//        }
//        return ans;
        HashMap<String,List<String>> map=new HashMap<>();
        for(String s:strs){
            helper(s,map);
        }
        return new ArrayList<>(map.values());
    }
    private void helper(String s,HashMap<String,List<String>> map){
        int[] countArr=new int[26];
        for(char c:s.toCharArray()){
            countArr[c-'a']++;
        }
        map.computeIfAbsent(Arrays.toString(countArr),arr->new ArrayList<>()).add(s);
    }
}

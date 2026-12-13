class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
         
        HashMap<String,List<String>> map = new HashMap<>();
        for(String word : strs){
               char[] arr = word.toCharArray();
               Arrays.sort(arr);
               String s = new String(arr);

               map.computeIfAbsent(s,z -> new ArrayList<>()).add(word);
        
        }

        List<List<String>> ans = new ArrayList<>();

        for(List<String> n: map.values()){
            ans.add(n);
        }

        return ans;

    }
}
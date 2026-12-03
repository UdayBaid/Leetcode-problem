class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>>map=new HashMap<>();
        for(String Str:strs){
            char arr[]=Str.toCharArray();
            Arrays.sort(arr);
            String str=new String(arr);
            map.putIfAbsent(str,new ArrayList<>());
            map.get(str).add(Str);
        }
        return new ArrayList<>(map.values());
    }
}
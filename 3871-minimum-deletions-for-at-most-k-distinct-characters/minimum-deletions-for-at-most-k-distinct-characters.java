class Solution {
    public int minDeletion(String s, int k) {
        int arr[]=new int[26];
        for(char ch:s.toCharArray()){
            arr[ch-'a']++;
        }
        Arrays.sort(arr);
        return Arrays.stream(arr, 0, 26 - k).sum();
    }
}
class Solution {
    public int distributeCandies(int[] candyType) {
        int n=candyType.length;
        int min=Integer.MIN_VALUE;
        HashSet<Integer> set=new HashSet<>();
        for(int num:candyType){
            set.add(num);
        }
        int diffcan=set.size();
        min=Math.min(diffcan,n/2);
        return min;
    }
}
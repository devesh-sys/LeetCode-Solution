class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        int arr[]=new int[num_people];
        int i=0;
        int j=1;
        while(candies>0){
            int give=Math.min(j,candies);
            arr[i]+=give;;
            candies-=give;
            j++;
            i=(i+1)%num_people;
        }
        return arr;
    }
}
class Solution {
    public String countAndSay(int n) {
        String num="1";
        int i=1;
        while(i<n){
            StringBuilder sb=new StringBuilder();
            int count=1;
            for(int j=1;j<num.length();j++){
                if(num.charAt(j)==num.charAt(j-1)){
                    count++;
                }else{
                    sb.append(count);
                    sb.append(num.charAt(j-1));
                    count=1;
                }
            }
            i++;
            sb.append(count);
            sb.append(num.charAt(num.length()-1));
            num=sb.toString();
        }
        return num;
    }
}
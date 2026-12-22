class Solution {
    public int myAtoi(String s) {
        long ans=0;
        int sign=1;
        int j=0;
        boolean started=false;
        while(j<s.length()){
            if(s.charAt(j)==' '&& !started){
                j++;
            }
            else if((s.charAt(j)=='-'|| s.charAt(j)=='+')&& !started){
                if(s.charAt(j)=='-'){
                sign=sign*(-1);}
                j++;
                started=true;
            }
            else if(s.charAt(j)>='0' && s.charAt(j)<='9'){
                int digit=s.charAt(j)-'0';
                if(ans>(Integer.MAX_VALUE -digit)/10){
                    return(sign==1)?Integer.MAX_VALUE:Integer.MIN_VALUE;
                }
                ans=ans*10 + digit;
                j++;
                started=true;
            }
            else{
                break;
            }
        }
        
   return (int)(sign*ans); }
}
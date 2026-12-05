class Solution {
    public boolean backspaceCompare(String s, String t) {
        String a="";
        String b="";

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='#'){
                if(a.length()!=0){
                a=a.substring(0,a.length()-1);
            }
            }
            else if(s.charAt(i)!='#'){
                a=a+String.valueOf(s.charAt(i));
            }
        }

        for(int i=0;i<t.length();i++){
            if(t.charAt(i)=='#' ){
                if(b.length()!=0){
                b=b.substring(0,b.length()-1);
            }
            }
            else if(t.charAt(i)!='#'){
                b=b+String.valueOf(t.charAt(i));
            }
        }

        System.out.println(a);
        System.out.println(b);
        if(a.equals(b)){
            return true;
        }
        else{
            return false;
        }

    }
}
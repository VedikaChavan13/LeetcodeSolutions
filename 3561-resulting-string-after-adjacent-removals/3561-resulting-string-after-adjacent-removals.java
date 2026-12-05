class Solution {
    public String resultingString(String s) {
        StringBuilder res= new StringBuilder();

        for(int i=0;i<s.length();i++){
            char curr= s.charAt(i);
            if(res.length()>0){
                char last=res.charAt(res.length()-1);

                int diff= Math.abs(curr-last);

                if(diff==1 || diff==25){
                    res.deleteCharAt(res.length()-1);
                    continue;
                }
            }

            res.append(s.charAt(i));

            
        }

        return res.toString();
    }
}
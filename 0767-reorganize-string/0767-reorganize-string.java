class Solution {
    public String reorganizeString(String s) {
        int[] arr= new int[26];

        for(int i=0;i<s.length();i++){
              arr[s.charAt(i) - 'a']++;
        }

        int max=0;
        int letter=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
                letter=i;
            }
        }

        if(max>(s.length()+1)/2) return "";

        int idx=0;
        char[] result= new char[s.length()];
        //for max element
        while(arr[letter]>0){
            result[idx]= (char)(letter+'a');
            idx+=2;
            arr[letter]--;
        }

        //for remaining element 

        for(int i=0;i<arr.length;i++){
            
            while(arr[i]>0){
                if(idx>=result.length) idx=1;
                result[idx]= (char) (i+'a');
                idx+=2;
                arr[i]--;
            } 
        }

        return String.valueOf(result);



    }
}
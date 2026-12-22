class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map= new HashMap<>();
        

        for(char ch: s.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        ArrayList<Integer> freq= new ArrayList<>(map.values());

        Collections.sort(freq);

        int delete= map.size()-k;
        int ans=0;

        for(int i=0;i<delete;i++){
            ans+=freq.get(i);
        }
        
        return ans;


        
    }
}
class Solution {
    public void dfs(List<List<Integer>> rooms, int source,List<Boolean>visited){
        visited.set(source,true);

        for(int val: rooms.get(source)){
            if(!visited.get(val)){
                dfs(rooms,val,visited);
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        List<Boolean> visited= new ArrayList<>();
        for(int i = 0; i < rooms.size(); i++){
                visited.add(false);
        }

        dfs(rooms,0,visited);

        for(boolean x: visited){
            if(x==false){
                return false;
            }
        }

        return true;
    }
}
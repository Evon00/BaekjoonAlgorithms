import java.util.*;

class Solution {
    public String[] solution(String[] players, String[] callings) {
        
        // 현재 등수에 대한 hashmap
        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < players.length; i++){
            map.put(players[i],i);
        }
        
        // callings 기반 찾기
        //  -> 바로 앞 선수 찾고
        //  -> 위치 교체
        //  -> hashmap에 해당 값 업데이트
        for(int i = 0; i < callings.length; i++){
            
            String call = callings[i];
            
            int callIndex = map.get(call);
            
            String beforePlayer = players[callIndex - 1];
            
            players[callIndex - 1] = call;
            players[callIndex] = beforePlayer;
            
            map.put(call,callIndex-1);
            map.put(beforePlayer, callIndex);
            
        }
        
        // players 반환
        return players;
        
    }
}
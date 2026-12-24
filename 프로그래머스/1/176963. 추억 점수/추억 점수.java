import java.util.*;

class Solution {
    public int[] solution(String[] name, int[] yearning, String[][] photo) {
        
        ArrayList<Integer> list = new ArrayList<>();
        
        // name, yearning으로 hashmap 설정
        HashMap<String, Integer> map = new HashMap<>();
        
        for(int i = 0; i < name.length; i++){
            map.put(name[i],Integer.valueOf(yearning[i]));
        }
        
        // photo for -> hashmap에서 찾고 있으면 +, 없으면 0
        for(int i = 0; i < photo.length; i++){
            
            Integer result = 0;
            
            for(int j = 0; j < photo[i].length; j++){
                result += map.getOrDefault(photo[i][j], 0);
            }
            
            list.add(result);
        }
        
        return list.stream()
           .mapToInt(Integer::intValue)
           .toArray();
    }
}
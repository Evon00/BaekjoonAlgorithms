import java.util.*;

class Solution {
    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {
                
        // ext 기반 인덱스 추출
        HashMap<String, Integer> map = new HashMap<>();
        map.put("code", 0);
        map.put("date", 1);
        map.put("maximum", 2);
        map.put("remain", 3);
        
        int index = map.get(ext);
        int sortIndex = map.get(sort_by);
        
        // data for -> val_ext보다 작은 ext 확인
        //  -> list에 넣어두기
        List<int[]> list = new ArrayList<>();

        for(int i = 0; i < data.length; i++){
            if(data[i][index] < val_ext){
                list.add(data[i]);
            }
        }
        
        // 해당 값을 sort_by 기준으로 오름차순 진행
        list.sort((a,b) -> a[sortIndex] - b[sortIndex]);
        return list.toArray(new int[list.size()][]);
        
    }
}
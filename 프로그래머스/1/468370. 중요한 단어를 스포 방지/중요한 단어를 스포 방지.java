import java.util.*;

class Solution {
    public int solution(String message, int[][] spoiler_ranges) {
        
        // 스포 방지 구간
        // 중요 단어가 몇개?
        
        // 인덱스 -> 이거에 닿는 모든 단어들이 다 스포방지 단어
        // 중요 단어 판별 조건
        //  -> 스포 방지, 스포 x 인 단어에 등장한적 없는것, 이전 스포 방지 단어와 중복 x
        
        // 1. 각단어 시작 인덱스, 길이 저장
        List<WordInfo> wordInfoList = new ArrayList<>();
        
        int start = 0;
        for(int i = 0; i <= message.length(); i++){
            
            if(i == message.length() || message.charAt(i) == ' ') {
                
                if(start < i){
                    String word = message.substring(start,i);
                    wordInfoList.add(new WordInfo(word,start));
                }
                
                start = i + 1;
                
            }
        }
        
        int n = wordInfoList.size();

        
        // 2. spoiler_ranges를 확인후, 각 단어가 스포일러 단어인지 판별
        
        int[] remaining = new int[n];

        Set<String> normalWords = new HashSet<>();
        Set<String> revealedWords = new HashSet<>();
        
        for(int i = 0; i < n; i++){
            WordInfo word = wordInfoList.get(i);
            
            int wordStart = word.start;
            int wordEnd = word.start + word.length - 1;
            
            for (int[] range : spoiler_ranges) {
                int rangeStart = range[0];
                int rangeEnd = range[1];

                if (wordStart <= rangeEnd && wordEnd >= rangeStart) {
                    remaining[i]++;
                }
            }
            
            // 일반 단어들
            if (remaining[i] == 0) {
                normalWords.add(word.word);
            }
            
        }
        
        // 3. 스포일러 단어와 똑같이 일치하는 단어 확인
        //      -> 없고, 중요 단어 저장소에 해당 단어가 없다면 +1
        //      -> 그외에는 0
        int answer = 0;

        for (int[] range : spoiler_ranges) {

            int rangeStart = range[0];
            int rangeEnd = range[1];

            for (int i = 0; i < n; i++) {

                WordInfo word = wordInfoList.get(i);

                int wordStart = word.start;
                int wordEnd = word.start + word.length - 1;

                // 현재 구간과 겹치지 않는 단어
                if (wordStart > rangeEnd || wordEnd < rangeStart) {
                    continue;
                }

                // 현재 구간을 해제
                remaining[i]--;

                // 모든 스포일러 구간이 해제된 경우
                if (remaining[i] == 0) {

                    if (!normalWords.contains(word.word)
                        && !revealedWords.contains(word.word)) {
                        answer++;
                    }

                    // 중요 단어 여부와 관계없이 중복 기록
                    revealedWords.add(word.word);
                }
            }
        }
        
        return answer;
        
        
    }
}

class WordInfo {
    String word;
    int start;
    int length;
    
    WordInfo(String word, int start){
        this.word = word;
        this.start = start;
        this.length = word.length();
    }
    
}
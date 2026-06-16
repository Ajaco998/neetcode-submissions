class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> masterMap = new HashMap<>();
            for (String s : strs) {
                Map<Character, Integer> currWordLetScore = getWordCounts(s);
                if(masterMap.containsKey(currWordLetScore)) {
                    masterMap.get(currWordLetScore).add(s);
                } else {
                    List<String> tmpList = new ArrayList<>();
                    tmpList.add(s);
                    masterMap.put(currWordLetScore, tmpList);
                }
            }
            List<List<String>> result = new ArrayList<>(masterMap.values());
            return result;
        
    }
    private static Map<Character, Integer> getWordCounts(String x) {
		Map<Character, Integer> wordCount = new HashMap<>();
		for (int ascii = 'a'; ascii <= 'z'; ascii++) {
			char c = (char) ascii;
			wordCount.put(c, 0);
		}
		for(Character c : x.toCharArray()) {
			wordCount.put(c, wordCount.get(c) + 1);
		}
		return wordCount;
    }   
}

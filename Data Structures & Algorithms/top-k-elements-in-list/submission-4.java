class Solution {
    public int[] topKFrequent(int[] nums, int k) {
		Map<Integer, Integer> counts = new HashMap<>();
		List<Integer> tmpList = new ArrayList<>();
		int[] out = null;
		for(int x : nums) {
			if(counts.containsKey(x)) {
				counts.put(x, counts.get(x) + 1);
			} else {
				counts.put(x, 1);
			}
		}
		tmpList = getTopValues(counts, k);
		out = tmpList.stream().mapToInt(i->i).toArray();
		return out;
	}
	
	/**
	 * Helper method to return the 'k' (input) keys that have the highest values in a map
	 * @param valueMap
	 * @return List of integers that represent the keys with the highest values
	 */
	private static List<Integer> getTopValues(Map<Integer, Integer> valueMap, int k) {
		List<Integer> highestValueKeys = valueMap.entrySet().stream()
				.sorted((a, b) -> b.getValue().compareTo(a.getValue()))
				.limit(k)
				.map(Map.Entry::getKey)
				.toList();
		return highestValueKeys;
	}
	
	
}

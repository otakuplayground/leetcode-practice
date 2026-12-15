
import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {

        List<Integer> result = new ArrayList<>();

        int n = s.length();
        int k = words.length;

        if (k == 0) return result;

        int len = words[0].length();
        int total = k * len;

        if (n < total) return result;

      
        Map<String, Integer> map = new HashMap<>();
        int id = 0;

        for (String word : words) {
            if (!map.containsKey(word)) {
                map.put(word, id++);
            }
        }

        int[] required = new int[id];

        for (String word : words) {
            required[map.get(word)]++;
        }

       
        for (int offset = 0; offset < len; offset++) {

            int left = offset;
            int count = 0;

            int[] seen = new int[id];

            for (int right = offset;
                 right + len <= n;
                 right += len) {

                Integer wordId = map.get(
                    s.substring(right, right + len)
                );

                if (wordId == null) {
                    Arrays.fill(seen, 0);
                    count = 0;
                    left = right + len;
                    continue;
                }

                seen[wordId]++;
                count++;

                while (seen[wordId] > required[wordId]) {

                    int leftId = map.get(
                        s.substring(left, left + len)
                    );

                    seen[leftId]--;
                    count--;
                    left += len;
                }

                if (count == k) {

                    result.add(left);

                    int leftId = map.get(
                        s.substring(left, left + len)
                    );

                    seen[leftId]--;
                    count--;
                    left += len;
                }
            }
        }

        return result;
    }
}

// Definition for a pair
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
// Definition for a Pair:
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }


public class Solution {
    public List<List<Pair>> insertionSort(List<Pair> pairs) {
        List<List<Pair>> states = new ArrayList<>();
        int n = pairs.size();

        for (int i = 0; i < n; i++) {
            int j = i - 1;

            // Shift elements greater than pairs.get(j + 1) to the right.
            // Using strict '>' preserves relative order for equal keys (stability).
            while (j >= 0 && pairs.get(j).key > pairs.get(j + 1).key) {
                Pair temp = pairs.get(j);
                pairs.set(j, pairs.get(j + 1));
                pairs.set(j + 1, temp);
                j--;
            }

            // Record a snapshot of the current list after the i-th insertion
            states.add(new ArrayList<>(pairs));
        }

        return states;
    }
}

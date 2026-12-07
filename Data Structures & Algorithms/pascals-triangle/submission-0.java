

class Solution {
    // Helper method to generate a single row (1-based indexing)
    public List<Integer> generateRow(int row) {
        long ans = 1;
        List<Integer> ansRow = new ArrayList<>();
        
        // The first element of every row is always 1
        ansRow.add(1); 
        
        // Calculate the remaining elements using the nCr formula optimization
        for (int col = 1; col < row; col++) {
            ans = ans * (row - col);
            ans = ans / col;
            ansRow.add((int) ans);
        }
        return ansRow;
    }

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        
        // Generate each row from 1 to numRows and add it to the final list
        for (int i = 1; i <= numRows; i++) {
            ans.add(generateRow(i));
        }
        return ans;
    }
}

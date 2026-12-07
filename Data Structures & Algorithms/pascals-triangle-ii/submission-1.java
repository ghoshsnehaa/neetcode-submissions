class Solution {
    public List<Integer> getRow(int rowIndex) {
        long ans=1;
        List<Integer> row=new ArrayList<>();
        row.add(1);
        for(int col=1;col<=rowIndex;col++)
        {
            ans=ans*(rowIndex+1-col);
            ans=ans/col;
            row.add((int)ans);

        }
        return row;
        
    }
}
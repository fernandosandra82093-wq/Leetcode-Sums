class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> al = new ArrayList<>();
        
        int minrow = 0;
        int maxrow = matrix.length-1;
        int mincol = 0;
        int maxcol = matrix[0].length-1;

        int count = 0;
        int total = matrix.length * matrix[0].length;

        while(count < total){
            for(int i=mincol;i<=maxcol && count<total;i++){
                int val = matrix[minrow][i];
                al.add(val);
                count++;
            }
            minrow++;

            for(int i = minrow;i<=maxrow && count<total;i++){
                int val = matrix[i][maxcol];
                al.add(val);
                count++;
            }
            maxcol--;

            for(int i=maxcol;i>=mincol && count<total ;i--){
                int val = matrix[maxrow][i];
                al.add(val);
                count++;
            }
            maxrow--;

            for(int i=maxrow;i>=minrow && count<total;i--){
                int val = matrix[i][mincol];
                al.add(val);
                count++;
            }
            mincol++;
        }
           return al;
    }
}
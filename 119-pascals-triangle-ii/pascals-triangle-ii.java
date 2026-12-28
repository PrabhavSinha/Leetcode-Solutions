class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i <= rowIndex; i++){
            List<Integer> rows = new ArrayList<>();
            for(int j = 0; j <= i; j++){
                if(j == 0 || j == i){
                    rows.add(1);
                }
                else{
                    int sum = result.get(i - 1).get(j - 1) + result.get(i - 1).get(j);
                    rows.add(sum);
                }
            }
            result.add(rows);
        }
        return result.get(result.size()-1);
    }
}
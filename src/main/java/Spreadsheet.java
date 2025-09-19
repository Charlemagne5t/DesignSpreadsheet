class Spreadsheet {
    int[][] table;
    public Spreadsheet(int rows) {
        table = new int[rows][26];
    }
    
    public void setCell(String cell, int value) {
        int col = cell.charAt(0) - 'A';
        int row = 0;
        for(int i = 1; i < cell.length(); i++) {
            row *= 10;
            row += cell.charAt(i) - '0';
        } 
        System.out.println(row + " " + col);
        table[row - 1][col] = value;
    }
    
    public void resetCell(String cell) {
        int col = cell.charAt(0) - 'A';
        int row = 0;
        for(int i = 1; i < cell.length(); i++) {
            row *= 10;
            row += cell.charAt(i) - '0';
        } 
        table[row - 1][col] = 0;
    }
    
    public int getValue(String formula) {
        String f = formula.substring(1);
        String[] vals = f.split("\\+");
        String v1 = vals[0];
        String v2 = vals[1];
        return toNum(v1) + toNum(v2);

    }
    private int toNum(String str) {
        if(Character.isLetter(str.charAt(0))) {
            int col = str.charAt(0) - 'A';
            int row = 0;
            for(int i = 1; i < str.length(); i++) {
                row *= 10;
                row += str.charAt(i) - '0';
            }
            return table[row- 1][col];  
        }else return Integer.parseInt(str);
    }
}
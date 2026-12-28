class Demo{
    public static void main(String args[]){
        int[][] twoD=new int[4][3];
        
        for(int i=0;i<twoD.length;i++){
            for( int j=0;j<twoD[i].length;j++){
               System.out.print(twoD[i][j]);
            }
            System.out.println();
        }
    }
}

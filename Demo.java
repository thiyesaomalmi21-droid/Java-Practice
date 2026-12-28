class Demo{
    public static void main(String args[]){
        int[][] twoD=new int[][]{{1,2,3,4,5,6},{7,8,9,10},{11,12,13,14,15},{16,17,18}};
        
        for(int i=0;i<twoD.length;i++){
            System.out.print("The length of the Array -> "+twoD[i].length+"\t");
            for( int j=0;j<twoD[i].length;j++){
               System.out.print(twoD[i][j]+" " );
            }
            System.out.println();
        }
    }
}

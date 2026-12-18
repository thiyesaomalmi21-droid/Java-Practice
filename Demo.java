class Demo{
    public static void main(String args[]){
        String sf=String.format("%4$d,%3$d",100,200,300,400);
        System.out.println(sf);
    }
}

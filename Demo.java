interface Vehicle{
    public void park();
}
class Demo{
    public static void main(String args[]){
        Vehicle v1=new Vehicle(){
            public void park(){
                System.out.println("Anonymous inner");
            }
        };
        
        v1.park();
    }
}

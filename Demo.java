import java.util.*;
class Demo{
    public static int[] interger={10,20,30,10};
    public static boolean check(int[] newArr,int value){
        if(newArr.length==0){
            return false;
        }else{
            for(int i=0;i<newArr.length;i++){
                if(newArr[i]==value){
                    return true;
                }
            }
            return false;
        }
        
    }
    public static int[] extendArray(int[] newArr){
        int[] temp=new int[newArr.length+1];
        if(newArr.length==0){
            return newArr=temp;
        }else{
            for(int i=0;i<newArr.length;i++){
                temp[i]=newArr[i];
            }
            return newArr=temp;
        }
    }
    
    public static void removeDuplicate(){
       int[] newArr=new int[0];
       
       boolean x=check(newArr,interger[0]);
       
       //System.out.println(x);
       newArr=extendArray(newArr);
       newArr[newArr.length-1]=interger[0];
       
        for(int i=1;i<=newArr.length;i++){
            if(!check(newArr,interger[i])){
               newArr=extendArray(newArr);
               newArr[newArr.length-1]=interger[i];
            }
        }
       
       interger=newArr; 
    }
    
    
    public static void main(String args[]){
        System.out.println(Arrays.toString(interger));//10,20,30,10
        removeDuplicate();
        System.out.println(Arrays.toString(interger));//10,20,30
    }
}

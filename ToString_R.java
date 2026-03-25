public class ToString_R {
    public static void main(String[]args){
        try{
            System.out.println("try block executed");
            int a = 20/0;
            System.out.println("try after execution");
        }
        catch(Exception e){
            System.out.println("catch block executed");
            
            System.out.println(e.toString());
        }
    }
}

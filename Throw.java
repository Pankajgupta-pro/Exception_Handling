public class Throw {
    public static void main(String[]args ){
        try{
            System.out.println("try block is executed");
            int age = 16;
            if(age<18){
                throw new Exception("not eligible for vote");
            }
        }
        catch(Exception e){
            System.out.println("Handled   " + e.getMessage());

        }
    }
}

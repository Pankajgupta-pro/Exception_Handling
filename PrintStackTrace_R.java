class PrintStackTrace_R{
    public static void main(String[]args){
        try{
            System.out.println("try block is executed");
            int a = 20/0;

            System.out.println("after try block execution");
        }
        catch(Exception p){
            System.out.println("catch bloick executed");
            p.printStackTrace();
        }
    }
}
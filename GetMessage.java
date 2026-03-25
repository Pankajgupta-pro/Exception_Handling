class GetMessage{
    public static void main(String[]args){
        
        try{
            System.out.println("try block got executed");
            int a = 10/0;
            System.out.println("try block after exception");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            
            System.out.println("catch block get executed");
        }
    }
}
class Finally{
    public static void main(String[]args){
        try{
            System.out.println("try block executed");
            int a = 30/0;
            System.out.println("after exception try block executed");
        }
        catch(Exception e){
            System.out.println("catch block executed");
            e.printStackTrace();
        }
        finally{
            System.out.println("cleanup code, finall block is always executed either exception occor or not");
        }
    }
}
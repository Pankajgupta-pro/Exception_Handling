class Test_Throws{
    void divide() throws ArithmeticException{
        int a = 10;
        int b = 0;
        int result = a/b;


    }
}
class Throws{
    public static void main(String[]args){
        Test_Throws t = new Test_Throws();
        try{
            t.divide();
        }
        catch(Exception e ){
            e.printStackTrace();
        }

    }
}
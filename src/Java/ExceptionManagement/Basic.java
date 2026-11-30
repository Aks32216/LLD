package Java.ExceptionManagement;

public class Basic {
    public static void main(String[] args) {
//        int a=10/0; // throws Arithmetic exception
//        main(args); // throws stack overflow error

        System.out.println("=== without try-catch ===");
        int a=5;
        int b=0;

//        methodA(a,b);

        System.out.println("=== with try-catch ===");
        try{
            methodA(a,b); // Arithemtic exception, handled by Arithmetic block
            String st=null;
            st.length(); // NPE, handled by generic Exception block
        } catch (ArithmeticException ae){
            System.out.println("divide by zero exception. Enter again");
        } catch (Exception e){
            System.out.println(e.getMessage());
        } finally {
            System.out.println("This block will always run");
        }
        System.out.println("after exception handling");
    }

    private static void methodA(int a,int b){
        methodB(a,b);
    }

    private static void methodB(int a,int b){
        System.out.println(a/b);
    }
}

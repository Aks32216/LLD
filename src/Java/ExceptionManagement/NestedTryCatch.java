package Java.ExceptionManagement;

public class NestedTryCatch {
    public static void main(String[] args) {
        int a=5;
        int b=0;
        System.out.println("=== Inner try handles its own exception ===");
        try{
            try {
                System.out.println(a/b);
            } catch (ArithmeticException ae){
                System.out.println("Inner Exception Block");
                System.out.println(ae.getMessage());
            } finally {
                System.out.println("Inner Finally Block");
            }
        } catch (Exception e){
            System.out.println("Outer Exception Block");
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Outer Finally Block");
        }

        System.out.println("=== Inner try does not handle exception ===");

        try{
            try {
                System.out.println(a/b);
            } catch (NullPointerException npe){
                System.out.println("Inner Exception Block");
                System.out.println(npe.getMessage());
            } finally {
                System.out.println("Inner Finally Block");
            }
        } catch (Exception e){
            System.out.println("Outer Exception Block");
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Outer Finally Block");
        }
    }
}

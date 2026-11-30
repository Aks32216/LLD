package Java.ExceptionManagement;

import java.io.FileReader;
import java.io.IOException;

public class CheckedVsUnchecked {
    public static void main(String[] args) {
        try {
//            System.out.println(5/0);
//            String s=null;
//            s.length();
            Object obj="hello";
            Integer i=(Integer) obj;
        } catch(ArithmeticException ae){
            System.out.println("Arithmetic Exception");
            System.out.println(ae.getMessage());
        } catch (NullPointerException npe) {
            System.out.println("Null Pointer exception");
            System.out.println(npe.getMessage());
        }
        catch (Exception e){
            System.out.println("Generic Exception");
            System.out.println(e.getMessage());
        }
//        catch (NullPointerException npe){ // catch error must be define from specific to generic
//            System.out.println("Null pointer exception");
//            System.out.println(npe.getMessage());
//        }

        System.out.println("=== CHECKED must be handled ===");
        try {
            readFile("notest.txt");
        } catch (IOException ioe){
            System.out.println("checked handled: "+ioe.getClass().getSimpleName());
        }
    }

    static void readFile(String path) throws IOException{
        new FileReader(path).close();
    }
}

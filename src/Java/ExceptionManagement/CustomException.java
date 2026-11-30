package Java.ExceptionManagement;

public class CustomException {
    public static void main(String[] args) {
        try {
            checkEligibility(-4);
        } catch (InvalidAgeException iae){
            System.out.println(iae.getMessage());
        }
    }

    private static void checkEligibility(int age) throws InvalidAgeException{
        if(age<=0){
            throw new InvalidAgeException("Age cannot be negative");
        }

        if(age>=18){
            System.out.println("Eligible");
        }
    }
}

class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}

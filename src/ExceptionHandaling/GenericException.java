package ExceptionHandaling;

public class GenericException extends RuntimeException
{
    //Customizing your own exception class and making it flexible as per your requirements
    public GenericException(String message){
        super(message);
    }
}

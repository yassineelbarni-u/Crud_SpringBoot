package Spring.Crud.simple_app_spring;

public class PersonNotFoundException extends RuntimeException {
    public PersonNotFoundException(String  message) {

                super("Person not found with id: " + message);
    }
    
}

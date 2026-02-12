package Spring.Crud.simple_app_spring.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Spring.Crud.simple_app_spring.PersonNotFoundException;
import Spring.Crud.simple_app_spring.Repository.PersonRepository;
import Spring.Crud.simple_app_spring.model.Entity.Person;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/persons")
public class PersonController {
    
    //injecting the repository to interact with the database
    final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }


    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons() {
        return new ResponseEntity<>(personRepository.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable Long id) {
        return personRepository.findById(id)
        // if person is found, return it with 200 OK, otherwise return 404 Not Found
                .map(person -> new ResponseEntity<>(person, HttpStatus.OK))
                .orElseThrow(() -> new PersonNotFoundException("Person not found with id: " + id));

    }

    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        
        Person savedPerson = personRepository.save(person);
        if(savedPerson.getName().length() > 2){
            return new ResponseEntity<>(savedPerson, HttpStatus.CREATED);
        }else{
            throw new IllegalArgumentException("Name soo short");
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity <Person> updatePerson(@PathVariable Long id , @RequestBody Person person){
        Optional <Person> personOptional = personRepository.findById(id);

        if (personOptional.isPresent()){
            Person existingPerson = personOptional.get();

            existingPerson.setName(person.getName());
            existingPerson.setCity(person.getCity());
            existingPerson.setPhoneNumber(person.getPhoneNumber());

            Person updatedPerson = personRepository.save(existingPerson);
            return new ResponseEntity<>(updatedPerson, HttpStatus.OK);
        } else {
            throw new PersonNotFoundException("Person not found with id: " + id);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable Long id) {
        Optional<Person> personOptional = personRepository.findById(id);

        if (personOptional.isPresent()) {

            personRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            throw new PersonNotFoundException("Person not found with id: " + id);
        }
    }

}
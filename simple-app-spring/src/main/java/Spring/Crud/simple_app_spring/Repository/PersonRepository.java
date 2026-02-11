package Spring.Crud.simple_app_spring.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Spring.Crud.simple_app_spring.model.Entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {
    
    
    
}

package ex.demofour.person;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/person")
public class PersonController {

    private final PersonRepository personRepository;

    @GetMapping("/{id}")
    public Person findById(@PathVariable Long id) {
        return personRepository.findById(id).orElseThrow();
    }

    @GetMapping("/name")
    public Person findById(String name) {
        return personRepository.findByName(name).orElseThrow();
    }

    @GetMapping
    public List<@NonNull Person> findAll() {
        return personRepository.findAll();
    }

    @PostMapping
    public Person create(String name, int age) {
        return personRepository.save(new Person(name, age));
    }
}

package com.tatastrive.app;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/employees", "/app/employee"})
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping({"", "/all"})
    public List<Employee> list() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Employee get(@PathVariable int id) {
        return service.find(id);
    }

    @PostMapping({"", "/add"})
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@Valid @RequestBody EmployeeRequest input) {
        return service.create(input);
    }

    @PutMapping("/{id}")
    public Employee replace(@PathVariable int id, @Valid @RequestBody EmployeeRequest input) {
        return service.update(id, input);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}

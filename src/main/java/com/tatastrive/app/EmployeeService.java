package com.tatastrive.app;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<Employee> all() {
        return repository.findAll();
    }

    public Employee find(int id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    @Transactional
    public Employee create(EmployeeRequest input) {
        Employee record = new Employee();
        input.copyTo(record);
        return repository.save(record);
    }

    @Transactional
    public Employee update(int id, EmployeeRequest input) {
        Employee record = find(id);
        input.copyTo(record);
        return repository.save(record);
    }

    @Transactional
    public void delete(int id) {
        repository.delete(find(id));
    }
}

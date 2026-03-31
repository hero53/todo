package com.example.todo.sevice;

import com.example.todo.dto.TodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TodoService {
    private TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }


    public List<TodoResponse> findAll(int page, int size, String sortBy,String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        return repository.findAll(pageable)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TodoResponse findById(Long id){
        return repository.findById(id).map(this::toResponse).orElse(null);
    }

    public TodoResponse create(TodoRequest request) {
        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setTermine(request.isTermine());
        todo.setDateEcheance(request.getDateEcheance());
        return toResponse(repository.save(todo));
    }

    public List<TodoResponse> saveAll(List<TodoRequest> requests) {

        List<Todo> todos = requests.stream()
                .map(request -> {
                    Todo todo = new Todo();
                    todo.setTitle(request.getTitle());
                    todo.setDescription(request.getDescription());
                    todo.setTermine(request.isTermine());
                    todo.setDateEcheance(request.getDateEcheance());
                    return todo;
                })
                .toList();

        return repository.saveAll(todos)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TodoResponse update(long id,TodoRequest request){
        Todo todo = repository.findById(id).orElse(null);
        todo.setTitle(request.getTitle());
        todo.setTermine(request.isTermine());
        todo.setDescription(request.getDescription());
        todo.setDateEcheance(request.getDateEcheance());
        return toResponse(repository.save(todo));
    }

    public TodoResponse toggleStatus(long id){
        Todo todo = repository.findById(id).orElse(null);
        todo.setTermine(!todo.isTermine());
        return toResponse(repository.save(todo));
    }

    public void delete(Long id) {
        if(!repository.existsById(id)) {
            try {
                throw new ChangeSetPersister.NotFoundException();
            } catch (ChangeSetPersister.NotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        repository.deleteById(id);
    }

    private TodoResponse toResponse(Todo t){
        return new TodoResponse(t.getId(),t.getTitle(),t.getDescription(),t.isTermine(),t.getDateEcheance(), t.getProprete());
    }

}

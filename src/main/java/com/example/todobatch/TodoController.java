package com.example.todobatch;
import java.io.IOException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
@RestController
@RequestMapping("/api/todos")
public class TodoController {
 private final TodoRepository repository;
 private final BatchImportService importer;
 public TodoController(TodoRepository repository,BatchImportService importer){this.repository=repository;this.importer=importer;}
 @GetMapping public List<Todo> getAll(){return repository.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Todo create(@RequestBody Todo todo){return repository.save(todo);}
 @PostMapping("/import") public ImportSummary importCsv(@RequestParam("file") MultipartFile file) throws IOException {
  if(file.isEmpty()) throw new IllegalArgumentException("Upload a non-empty CSV file");
  return importer.importCsv(file);
 }
}
package com.example.todobatch;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
public class BatchImportService {
 private final TodoRepository repository;
 private final ExecutorService executor=Executors.newFixedThreadPool(Math.max(2,Runtime.getRuntime().availableProcessors()));
 public BatchImportService(TodoRepository repository){this.repository=repository;}
 public ImportSummary importCsv(MultipartFile file) throws IOException {
  List<String> lines=new ArrayList<>();
  try(BufferedReader br=new BufferedReader(new InputStreamReader(file.getInputStream(),StandardCharsets.UTF_8))){
   String line; while((line=br.readLine())!=null) lines.add(line);
  }
  if(!lines.isEmpty() && lines.get(0).toLowerCase(Locale.ROOT).contains("title")) lines.remove(0);
  AtomicInteger imported=new AtomicInteger();
  List<String> errors=Collections.synchronizedList(new ArrayList<>());
  List<CompletableFuture<Void>> futures=new ArrayList<>();
  for(int i=0;i<lines.size();i++){
   final int lineNo=i+2; final String line=lines.get(i).trim();
   if(line.isEmpty()) continue;
   futures.add(CompletableFuture.runAsync(()->{
    try {
     String[] parts=line.split(",",-1);
     if(parts[0].trim().isEmpty()) throw new IllegalArgumentException("Title is empty");
     String title=parts[0].trim().replaceAll("^\\\"|\\\"$","");
     boolean completed=parts.length>1 && Boolean.parseBoolean(parts[1].trim());
     repository.save(new Todo(title,completed)); imported.incrementAndGet();
    } catch(Exception e){errors.add("Line "+lineNo+": "+e.getMessage());}
   },executor));
  }
  CompletableFuture.allOf(futures.toArray(new CompletableFuture<?>[0])).join();
  return new ImportSummary(lines.size(),imported.get(),errors);
 }
}
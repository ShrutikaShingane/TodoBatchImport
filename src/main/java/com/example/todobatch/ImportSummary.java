package com.example.todobatch;
import java.util.List;
public class ImportSummary {
 private final int rowsRead, imported;
 private final List<String> errors;
 public ImportSummary(int rowsRead,int imported,List<String> errors){this.rowsRead=rowsRead;this.imported=imported;this.errors=errors;}
 public int getRowsRead(){return rowsRead;}
 public int getImported(){return imported;}
 public List<String> getErrors(){return errors;}
}
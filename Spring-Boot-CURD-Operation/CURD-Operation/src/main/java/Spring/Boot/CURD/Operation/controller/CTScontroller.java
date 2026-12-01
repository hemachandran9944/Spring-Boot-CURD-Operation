package Spring.Boot.CURD.Operation.controller;

import Spring.Boot.CURD.Operation.modules.CTSmodules;
import Spring.Boot.CURD.Operation.service.CTSservice;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("api/CTS")
public class CTScontroller {


    
    @Autowired
    private CTSservice service;







    @PostMapping("/creat")
    public ResponseEntity<CTSmodules> creat(@Valid @RequestBody CTSmodules modules) throws Exception {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.creat(modules));
        } catch (Exception e) {
            throw new RuntimeException("error-Message"+e.getMessage());
        }
    }




    @GetMapping("{id}/fectched")
    public ResponseEntity<CTSmodules> getById(@PathVariable Long id) throws Exception {
        CTSmodules modules = service.fectById(id);
        return ResponseEntity.status(HttpStatus.OK).body(modules);
    }




    @GetMapping
    public ResponseEntity<List<CTSmodules>> fetchedAlldata(){
        List<CTSmodules> fetched = service.getallEntity();
        return ResponseEntity.status(HttpStatus.OK).body(fetched);
    }



    @PutMapping("/{id}")
    public ResponseEntity<CTSmodules> update (@PathVariable Long id, @RequestBody CTSmodules modules){
        CTSmodules updateData = service.updateById(id, modules);
        return ResponseEntity.status(HttpStatus.OK).body(updateData);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.ok("Deleted successfully: " + id);
    }




    @DeleteMapping
    public ResponseEntity<String> deleteall() {
        long count = service.deleteAllEntity();
        return ResponseEntity.ok("Deleted successfully: "+ count );
    }

































}


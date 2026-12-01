package Spring.Boot.CURD.Operation.service;

import Spring.Boot.CURD.Operation.modules.CTSmodules;
import Spring.Boot.CURD.Operation.repository.CURDrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CTSservice {

    @Autowired
    private CURDrepository repository;


    public CTSmodules creat(CTSmodules modules){
        return repository.save(modules);
    }


    public CTSmodules fectById(Long id){
        return find(id);
    }


    public List<CTSmodules> getallEntity (){
        return repository.findAll();
    }


    public CTSmodules updateById(Long id, CTSmodules modules){

        CTSmodules findById = find(id);

        findById.setName(modules.getName());
        findById.setGmail(modules.getGmail());
        findById.setAge(modules.getAge());
        findById.setMark(modules.getMark());
        findById.setTitle(modules.getTitle());
        findById.setCompleted(modules.getCompleted());

        return repository.save(modules);


    }


    public void deleteById(Long id){
        CTSmodules deleted = repository.findById(id)
                .orElseThrow(()->new RuntimeException("user not foun"));

        repository.delete(find(id));
    }




    public long deleteAllEntity (){
        long  deleteAll = repository.count();
        repository.deleteAll();
        return deleteAll;
    }






    /*Helper*/
    CTSmodules find(Long id){
        return repository.findById(id).orElseThrow(()->new RuntimeException("user not found"));
    }

































































}

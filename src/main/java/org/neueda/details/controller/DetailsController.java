package org.neueda.details.controller;

import org.neueda.details.entity.Details;
import org.neueda.details.service.DetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/details")
public class DetailsController {
    @Autowired
    private DetailsService service;
    @PostMapping("/")
    public Details save(@RequestBody Details d){
        return service.save(d);
    }

    @GetMapping("/get")
    public List<Details> getAllDetails(){
        return service.getAllDetails();
    }
    @GetMapping("/{id}")
    public Details getDetailsById(@PathVariable Integer id,@RequestBody Details detail){
        return service.getDetailsById(id);
    }
    @DeleteMapping("/{id}")
    public void detailsDelete(@PathVariable Integer id){
        service.detailsDelete(id);
    }
    @PutMapping("/{id}")
    public Details updateDetails(@PathVariable Integer id,@RequestBody Details detail){
        detail.setId(id);
        return service.save(detail);
    }
}
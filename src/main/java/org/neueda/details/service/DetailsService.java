package org.neueda.details.service;

import org.neueda.details.entity.Details;
import org.neueda.details.repo.DetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetailsService {
    @Autowired
    private DetailsRepo repo;
    public Details save(Details det){
        return repo.save(det);
    }
    public List<Details> getAllDetails(){
        return repo.findAll();
    }
    public Details getDetailsById(Integer id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("Details not found"));
    }
    public void detailsDelete(Integer id){
        repo.deleteById(id);
    }
}

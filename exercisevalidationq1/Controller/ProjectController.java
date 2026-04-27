package com.example.exercisevalidationq1.Controller;

import com.example.exercisevalidationq1.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {
    ArrayList<Project> projects = new ArrayList<>();
    @GetMapping("/get")
    public ResponseEntity<?> getProjects (){
        return ResponseEntity.status(200).body(projects);
    }
    @PostMapping("/add")
    public ResponseEntity<?> addProject(@RequestBody @Valid Project project , Errors errors ){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        projects.add(project);
        return ResponseEntity.status(200).body("Project added successfully");

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProject(@PathVariable String id ,@RequestBody @Valid Project project , Errors errors ){
        if (errors.hasErrors()){
            String message =errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getID().equals(id)){
                projects.set(i,project);
                return ResponseEntity.status(200).body("Project Updated successfully ");
            }
        }
        return ResponseEntity.status(400).body("Project Not found !");

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable String id ){
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getID().equals(id)){
                projects.remove(i);
                return ResponseEntity.status(200).body("Project deleted successfully ");
            }
        }
        return ResponseEntity.status(400).body("Project Not found !");
    }
    @PutMapping("/change-status/{id}")
    public ResponseEntity<?> changeProjectStatus(@PathVariable String id){
        for (Project p :projects){
            if (p.getID().equals(id)){
                if(p.getStatus().equals("Not Started")){
                    p.setStatus("in Progress");
                    return ResponseEntity.status(200).body("Status  changed successfully ");
                }else if(p.getStatus().equals("in Progress")){
                    p.setStatus("Completed");
                    return ResponseEntity.status(200).body("Status  changed successfully ");
                }else
                    return ResponseEntity.status(400).body("invalid change for the status!");

            }
        }
        return ResponseEntity.status(400).body("Project Not found !");

    }
    @GetMapping("search-title/{title}")
    public  ResponseEntity<?> searchByTitle(@PathVariable String title){

        for (Project p :projects){
            if (p.getTitle().equalsIgnoreCase(title)){
                return ResponseEntity.status(200).body(p);
            }
        }
        return ResponseEntity.status(400).body("Project Not found !");


    }
    @GetMapping("/company-projects/{companyName}")
    public ResponseEntity<?> companyProjects(@PathVariable String companyName ){

        ArrayList<Project> company = new ArrayList<>();
        for (Project p :projects){
            if (p.getCompanyName().equals(companyName)){
                company.add(p);
            }
            if (company.isEmpty()){
                return  ResponseEntity.status(400).body("Project Not found !");
            }
        }return ResponseEntity.status(200).body(company);
    }



}

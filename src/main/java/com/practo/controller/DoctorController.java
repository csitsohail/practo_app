package com.practo.controller;

import com.practo.payload.DocDetailsResponse;
import com.practo.payload.DoctorDTO;
import com.practo.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("doc/api")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;


    //http://localhost:8080/doc/api
    @PostMapping
    public ResponseEntity<DoctorDTO>RegisterDocDetail(@RequestBody DoctorDTO doctorDTO){
        DoctorDTO dto =doctorService.registerDocDetail(doctorDTO);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorDTO>UpdateDocDetails(@PathVariable String id,@RequestBody DoctorDTO doctorDTO){
        DoctorDTO docDto=doctorService.UpdateDocDetails(id,doctorDTO);
        return new ResponseEntity<>(docDto,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>DeleteDoctorDetails(@PathVariable String id){
        doctorService.DeleteDoctorDetails(id);
        return new ResponseEntity<>("Doctor deleted By Id",HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorDTO>GetDoctorDetails(@PathVariable String id){
        DoctorDTO doctorDTO=doctorService.GetDoctorDetails(id);
        return new ResponseEntity<>(doctorDTO,HttpStatus.OK);
    }

    //http://localhost:8080/api/posts?pageNo=0&pageSize=3&sortBy=doctorName&sortDir=asc
    @GetMapping
    public ResponseEntity<DocDetailsResponse> getAllDocList(
            @RequestParam(name = "pageNo",required = false,defaultValue = "0") int pageNo,
            @RequestParam(name = "pageSize",required = false,defaultValue = "3")int pageSize,
            @RequestParam(name = "sortBy",required = false,defaultValue = "title") String sortBy,
            @RequestParam(name ="sortDir",required = false,defaultValue = "asc")String sortDir){
        DocDetailsResponse allPosts = doctorService.getAllDocList(pageNo, pageSize, sortBy, sortDir);
        return new ResponseEntity<>(allPosts,HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<DoctorDTO>> searchDoctor(@RequestParam String search){
        List<DoctorDTO> doclist=doctorService.searchByNameOrSpecializationOrHospital(search);
        return new ResponseEntity<>(doclist,HttpStatus.OK);
    }


}

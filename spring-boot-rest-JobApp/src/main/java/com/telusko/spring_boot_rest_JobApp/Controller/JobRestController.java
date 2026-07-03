package com.telusko.spring_boot_rest_JobApp.Controller;

import com.telusko.spring_boot_rest_JobApp.model.JobPost;
import com.telusko.spring_boot_rest_JobApp.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobRestController {

    @Autowired
    private JobService service;

    @GetMapping("JobPosts")
    public List<JobPost> getAllJobs(){
        return service.getAllJobs();
    }

    @GetMapping("JobPost/{postId}")
    public JobPost getJob(@PathVariable int  postId){
        return service.getJob(postId);

    }

    @PostMapping("JobPost")
    public void addJob(@RequestBody JobPost jobpost){

        service.addJob(jobpost);
    }

    @PutMapping("JobPost")
    public JobPost updateJob(@RequestBody JobPost jobPost){
        service.updateJob(jobPost);
        return service.getJob(jobPost.getPostId());
    }

    @DeleteMapping("JobPost/{deleteId}")
    public String deleteJob(@PathVariable int deleteId){
        service.deleteJob(deleteId);
        return "Deleted";
    }

    @GetMapping("load")
    public String loadData(){
        service.load();
        return "Success";
    }

    @GetMapping("JobPosts/keyword/{keyword}")
    public List<JobPost> SearchByKeyword(@PathVariable("keyword") String keyword){
        return  service.search(keyword);

    }
}

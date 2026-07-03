package com.telusko.spring_boot_rest_JobApp.service;

import com.telusko.spring_boot_rest_JobApp.model.JobPost;
import com.telusko.spring_boot_rest_JobApp.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepo jobrepo;

    public void addJob(JobPost jobpost){

        //jobrepo.addJob(jobpost);
        jobrepo.save(jobpost);
    }

    public List<JobPost> getAllJobs(){

       // return  jobrepo.getAllJobs();
        return jobrepo.findAll();
    }

    public JobPost getJob(int postId) {
        //return jobrepo.getJob(postId);

        return jobrepo.findById(postId).orElse(new JobPost());
    }

    public void updateJob(JobPost jobPost) {
        //jobrepo.updateJob(jobPost);
        jobrepo.save(jobPost);
    }

    public void deleteJob(int deleteId) {
        //jobrepo.deleteJob(deleteId);
        jobrepo.deleteById(deleteId);
    }

    public void load() {
        // arrayList to store JobPost objects
        List<JobPost> jobs =
                new ArrayList<>(List.of(
                        new JobPost(1, "Software Engineer", "Exciting opportunity for a skilled software engineer.", 3, List.of("Java", "Spring", "SQL")),
                        new JobPost(2, "Data Scientist", "Join our data science team and work on cutting-edge projects.", 5, List.of("Python", "Machine Learning", "TensorFlow")),
                        new JobPost(3, "Frontend Developer", "Create amazing user interfaces with our talented frontend team.", 2, List.of("JavaScript", "React", "CSS")),
                        new JobPost(4, "Network Engineer", "Design and maintain our robust network infrastructure.", 4, List.of("Cisco", "Routing", "Firewalls")),
                        new JobPost(5, "UX Designer", "Shape the user experience with your creative design skills.", 3, List.of("UI/UX Design", "Adobe XD", "Prototyping"))

                ));

        jobrepo.saveAll(jobs);

    }


    public List<JobPost> search(String keyword) {
        return jobrepo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }
}

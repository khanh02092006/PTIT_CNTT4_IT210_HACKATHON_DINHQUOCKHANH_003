package org.example.hn_ks24cntt4_dinhquockhanh_003.service;

import org.example.hn_ks24cntt4_dinhquockhanh_003.model.Course;
import org.example.hn_ks24cntt4_dinhquockhanh_003.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    public List<Course> getAll() {
        return repo.findAll();
    }

    public void save(Course c) {
        repo.save(c);
    }

    public void delete(Long id) {
        repo.delete(id);
    }
    public Course findById(Long id) {
        return repo.findById(id);
    }

    public void saveOrUpdate(Course c, MultipartFile file) {
        repo.saveOrUpdate(c, file);
    }
}
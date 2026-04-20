package org.example.hn_ks24cntt4_dinhquockhanh_003.repository;

import org.example.hn_ks24cntt4_dinhquockhanh_003.model.Course;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@Repository
public class CourseRepository {

    private List<Course> list = new ArrayList<>();

    public List<Course> findAll() {
        return list;
    }

    private static Long counter = 1L;

    public void save(Course c) {


        if (c.getId() == null) {
            c.setId(counter++);
            list.add(c);
        } else {

            for (Course item : list) {
                if (item.getId().equals(c.getId())) {
                    item.setCourseName(c.getCourseName());
                    item.setInstructor(c.getInstructor());
                    item.setDuration(c.getDuration());


                    if (c.getThumbnail() != null && !c.getThumbnail().isEmpty()) {
                        item.setThumbnail(c.getThumbnail());
                    }
                    return;
                }
            }
        }
    }

    public void delete(Long id) {
        list.removeIf(c -> id != null && id.equals(c.getId()));
    }
    public Course findById(Long id) {
        return list.stream()
                .filter(c -> id != null && id.equals(c.getId()))
                .findFirst()
                .orElse(null);
    }


}
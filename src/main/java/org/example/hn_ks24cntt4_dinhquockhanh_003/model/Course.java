package org.example.hn_ks24cntt4_dinhquockhanh_003.model;

import jakarta.validation.constraints.*;

public class Course {

    private Long id;

    @NotBlank(message = "Không được để trống")
    @Size(min = 5, max = 100, message = "5-100 ký tự")
    private String courseName;

    @NotBlank(message = "Không được để trống")
    private String instructor;

    @Min(value = 1, message = "Phải > 0")
    @Max(value = 500, message = "Tối đa 500")
    private Integer duration;

    private String thumbnail;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getThumbnail() { return thumbnail; }
    public void setThumbnail(String thumbnail) { this.thumbnail = thumbnail; }
}
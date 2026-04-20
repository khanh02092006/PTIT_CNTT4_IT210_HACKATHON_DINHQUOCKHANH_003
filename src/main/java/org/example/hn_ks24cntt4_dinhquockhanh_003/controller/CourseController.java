package org.example.hn_ks24cntt4_dinhquockhanh_003.controller;

import org.example.hn_ks24cntt4_dinhquockhanh_003.model.Course;
import org.example.hn_ks24cntt4_dinhquockhanh_003.service.CourseService;

import jakarta.servlet.ServletContext;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Controller
public class CourseController {

    @Autowired
    private CourseService service;

    @Autowired
    private ServletContext context;

    @GetMapping("/")
    public String list(Model model) {
        model.addAttribute("courses", service.getAll());
        return "list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("course", new Course());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("course") Course c,
                       BindingResult result,
                       @RequestParam("file") MultipartFile file) {

        if (result.hasErrors()) return "form";

        try {
            if (!file.isEmpty()) {
                String path = context.getRealPath("/uploads/");
                File dir = new File(path);
                if (!dir.exists()) dir.mkdirs();

                String name = file.getOriginalFilename();
                file.transferTo(new File(path + name));
                c.setThumbnail(name);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        service.save(c);
        return "redirect:/";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Long id) {
        service.delete(id);
        return "redirect:/";
    }
    @GetMapping("/edit")
    public String edit(@RequestParam("id") Long id, Model model) {
        Course c = service.findById(id);
        model.addAttribute("course", c);
        return "form";
    }
}
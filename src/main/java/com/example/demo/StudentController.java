package com.example.demo;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;

@Controller
@RequestMapping("/students")
public class StudentController {

    private static final String[] COURSES = {
        "Computer Science", "Engineering", "Medicine", "Arts", "Commerce",
        "Science", "Law", "Business Administration", "Design", "Mathematics"
    };
    private static final String[] STATUSES = {"ENROLLED", "GRADUATED", "DROPPED"};
    private static final int[] YEARS = {1, 2, 3, 4, 5, 6};

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("students", service.search(q));
        model.addAttribute("q", q);
        model.addAttribute("totalCount", service.countTotal());
        model.addAttribute("enrolledCount", service.countByStatus("ENROLLED"));
        model.addAttribute("graduatedCount", service.countByStatus("GRADUATED"));
        model.addAttribute("droppedCount", service.countByStatus("DROPPED"));
        return "students/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        Student s = new Student();
        s.setEnrollmentDate(LocalDate.now());
        s.setStatus("ENROLLED");
        model.addAttribute("student", s);
        model.addAttribute("courses", COURSES);
        model.addAttribute("statuses", STATUSES);
        model.addAttribute("years", YEARS);
        return "students/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.findById(id));
        model.addAttribute("courses", COURSES);
        model.addAttribute("statuses", STATUSES);
        model.addAttribute("years", YEARS);
        return "students/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Student student,
                       BindingResult result, Model model,
                       RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("courses", COURSES);
            model.addAttribute("statuses", STATUSES);
            model.addAttribute("years", YEARS);
            return "students/form";
        }
        boolean isNew = student.getId() == null;
        service.save(student);
        ra.addFlashAttribute("successMsg", isNew ? "Student added successfully." : "Student updated successfully.");
        return "redirect:/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("successMsg", "Student deleted successfully.");
        return "redirect:/students";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.findById(id));
        return "students/view";
    }
}

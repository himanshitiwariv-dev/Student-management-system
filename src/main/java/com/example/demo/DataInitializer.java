package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository repo;

    public DataInitializer(StudentRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;

        repo.save(student("Aarav Sharma",   "aarav.sharma@example.com",   "9876543210", "Computer Science",        1, 9.1, "2024-08-01", "ENROLLED"));
        repo.save(student("Priya Mehta",    "priya.mehta@example.com",    "9123456780", "Medicine",                2, 8.4, "2023-08-01", "ENROLLED"));
        repo.save(student("Rohan Verma",    "rohan.verma@example.com",    "9988776655", "Engineering",             3, 7.8, "2022-08-01", "ENROLLED"));
        repo.save(student("Sneha Patel",    "sneha.patel@example.com",    "9765432100", "Business Administration", 4, 8.9, "2021-08-01", "GRADUATED"));
        repo.save(student("Karan Singh",    "karan.singh@example.com",    "9654321000", "Law",                     2, 6.5, "2023-08-01", "ENROLLED"));
        repo.save(student("Aisha Khan",     "aisha.khan@example.com",     "9543210000", "Arts",                    1, 7.2, "2024-08-01", "ENROLLED"));
        repo.save(student("Vikram Nair",    "vikram.nair@example.com",    "9432100000", "Mathematics",             3, 9.4, "2022-08-01", "ENROLLED"));
        repo.save(student("Divya Reddy",    "divya.reddy@example.com",    "9321000000", "Commerce",                4, 7.0, "2021-08-01", "GRADUATED"));
        repo.save(student("Arjun Gupta",    "arjun.gupta@example.com",    "9210000000", "Computer Science",        2, 5.8, "2023-08-01", "DROPPED"));
        repo.save(student("Meera Joshi",    "meera.joshi@example.com",    "9100000001", "Design",                  1, 8.7, "2024-08-01", "ENROLLED"));
    }

    private Student student(String name, String email, String phone, String course,
                            int year, double gpa, String date, String status) {
        Student s = new Student();
        s.setName(name);
        s.setEmail(email);
        s.setPhone(phone);
        s.setCourse(course);
        s.setYear(year);
        s.setGpa(gpa);
        s.setEnrollmentDate(LocalDate.parse(date));
        s.setStatus(status);
        return s;
    }
}

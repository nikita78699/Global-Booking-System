package com.globalbooking.services;

import com.globalbooking.dtos.CreateOfferingRequest;
import com.globalbooking.entities.Offering;
import com.globalbooking.entities.Teacher;
import com.globalbooking.repositories.CourseRepository;
import com.globalbooking.repositories.OfferingRepository;
import com.globalbooking.repositories.TeacherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OfferingService {
    private final OfferingRepository offeringRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    public OfferingService(OfferingRepository offeringRepository, TeacherRepository teacherRepository, CourseRepository courseRepository) {
        this.offeringRepository = offeringRepository;
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public Offering createOffering(Long teacherId, CreateOfferingRequest req) {
        Teacher teacher = teacherRepository.findById(teacherId).orElseThrow(() -> new IllegalArgumentException("Teacher not found"));
        var course = courseRepository.findById(req.getCourseId()).orElseThrow(() -> new IllegalArgumentException("Course not found"));
        Offering o = new Offering();
        o.setTitle(req.getTitle());
        o.setTeacher(teacher);
        o.setCourse(course);
        o.setTeacherTimezone(req.getTeacherTimezone());
        return offeringRepository.save(o);
    }

    public List<Offering> getOfferingsByTeacher(Long teacherId) {
        return offeringRepository.findByTeacherId(teacherId);
    }
}

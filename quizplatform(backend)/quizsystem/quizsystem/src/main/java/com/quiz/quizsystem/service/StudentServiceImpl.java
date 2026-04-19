package com.quiz.quizsystem.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.quiz.quizsystem.dto.UpdatePasswordRequest;
import com.quiz.quizsystem.helper.Helper;
import com.quiz.quizsystem.model.Course;
import com.quiz.quizsystem.model.CourseEnroll;
import com.quiz.quizsystem.model.Student;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.repository.CourseRepository;
import com.quiz.quizsystem.repository.EnrollRepository;
import com.quiz.quizsystem.repository.StaffRepository;
import com.quiz.quizsystem.repository.UserRepository;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final EnrollRepository enrollRepository;

    private final CourseRepository courseRepository;
    private final StaffRepository staffRepository;

    private final UserRepository userRepository;

    public StudentServiceImpl(EnrollRepository enrollRepository, CourseRepository courseRepository, StaffRepository staffRepository, UserRepository userRepository) {
        this.enrollRepository = enrollRepository;
        this.courseRepository = courseRepository;
        this.staffRepository = staffRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CourseEnroll enrollCourse(Long userid, Long courseid) {
        User user = userRepository.findById(userid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Student student = staffRepository.findByStudentname(user.getUsername());
        if (student == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student profile not found");
        }

        Course course = courseRepository.findById(courseid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));

        boolean isenroll = existingEnroll(student, course);

        if (isenroll) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "student already enrolled");
        }

        CourseEnroll enroll = new CourseEnroll();
        enroll.setCourseid(course);
        enroll.setStudentid(student);
        enroll.setIsactive(true);

        return enrollRepository.save(enroll);
    }

    @Override
    public boolean existingEnroll(Student student, Course course) {
        CourseEnroll enroll = enrollRepository.findByCourseidAndStudentid(course, student);
        return enroll != null;
    }

    @Override
    public List<CourseEnroll> getAllCourseEnroll(Long userid) {
        User user = userRepository.findById(userid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Student student = staffRepository.findByStudentname(user.getUsername());
        if (student == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student profile not found");
        }

        List<CourseEnroll> courses = enrollRepository.findAllCourseEnrollByStudentid(student);
        if (courses == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Enrollment records not found");
        }

        return courses;
    }

    @Override
    public Course getCourseByid(Long id) {
        return courseRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
    }

    @Override
    public String updatePasswordStudent(UpdatePasswordRequest request) {

        User student = userRepository.findByUsername(request.getUsername());

        Helper vp = new Helper();

        if (student == null) {

            return "Student not found";

        }

        if (!student.getPassword().equals(request.getCurrentPassword())) {

            return "Current Password is incorrect";

        } else {

            if (vp.validatePassword(request.getNewPassword())) {
                student.setPassword(request.getNewPassword());

                userRepository.save(student);

                return "New Password is updated";

            } else {
                return "Password does not meet the condition";
            }

        }

    }

}

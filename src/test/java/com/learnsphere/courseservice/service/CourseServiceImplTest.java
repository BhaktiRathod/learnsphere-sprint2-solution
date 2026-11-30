package com.learnsphere.courseservice.service;

import com.learnsphere.courseservice.dto.CourseDTO;
import com.learnsphere.courseservice.entity.Course;
import com.learnsphere.courseservice.exception.DuplicateResourceException;
import com.learnsphere.courseservice.exception.ResourceNotFoundException;
import com.learnsphere.courseservice.mapper.CourseMapper;
import com.learnsphere.courseservice.repository.CourseRepository;
import com.learnsphere.courseservice.service.impl.CourseServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    private CourseServiceImpl courseService;

    private Course course;
    private CourseDTO courseDTO;

    @BeforeEach
    void setUp() {

        CourseMapper courseMapper = new CourseMapper();

        courseService =
                new CourseServiceImpl(courseRepository, courseMapper);

        course = new Course(
                1L,
                "Fullstack Java",
                "Complete guide",
                "Dr. Smith",
                12,
                199.99
        );

        courseDTO = new CourseDTO(
                1L,
                "Fullstack Java",
                "Complete guide",
                "Dr. Smith",
                12,
                199.99
        );
    }

    @Test
    void shouldCreateCourse() {

        when(courseRepository.existsByTitle("Fullstack Java"))
                .thenReturn(false);

        when(courseRepository.save(any(Course.class)))
                .thenReturn(course);

        CourseDTO result =
                courseService.createCourse(courseDTO);

        assertThat(result).isNotNull();
        assertThat(result.getTitle())
                .isEqualTo("Fullstack Java");

        verify(courseRepository)
                .save(any(Course.class));
    }

    @Test
    void shouldThrowExceptionForDuplicateCourse() {

        when(courseRepository.existsByTitle("Fullstack Java"))
                .thenReturn(true);

        assertThatThrownBy(
                () -> courseService.createCourse(courseDTO)
        )
                .isInstanceOf(DuplicateResourceException.class);

        verify(courseRepository, never())
                .save(any(Course.class));
    }

    @Test
    void shouldReturnAllCourses() {

        when(courseRepository.findAll())
                .thenReturn(List.of(course));

        List<CourseDTO> result =
                courseService.getAllCourses();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle())
                .isEqualTo("Fullstack Java");
    }

    @Test
    void shouldReturnCourseById() {

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(course));

        CourseDTO result =
                courseService.getCourseById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle())
                .isEqualTo("Fullstack Java");
    }

    @Test
    void shouldThrowExceptionWhenCourseNotFound() {

        when(courseRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThatThrownBy(
                () -> courseService.getCourseById(99L)
        )
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Course not found");
    }

    @Test
    void shouldUpdateCourse() {

        CourseDTO updatedDTO = new CourseDTO(
                1L,
                "Advanced Java",
                "Advanced course",
                "Dr. Smith",
                14,
                249.99
        );

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(course));

        when(courseRepository.existsByTitle("Advanced Java"))
                .thenReturn(false);

        when(courseRepository.save(any(Course.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0));

        CourseDTO result =
                courseService.updateCourse(1L, updatedDTO);

        assertThat(result.getTitle())
                .isEqualTo("Advanced Java");

        assertThat(result.getDurationWeeks())
                .isEqualTo(14);
    }

    @Test
    void shouldDeleteCourse() {

        when(courseRepository.findById(1L))
                .thenReturn(Optional.of(course));

        courseService.deleteCourse(1L);

        verify(courseRepository)
                .delete(course);
    }
}
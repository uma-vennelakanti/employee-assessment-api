package com.example.EmployeeAssessment.service;
import com.example.EmployeeAssessment.dto.*;
import com.example.EmployeeAssessment.entity.EmployeeEntity;
import com.example.EmployeeAssessment.exception.DuplicateResourceException;
import com.example.EmployeeAssessment.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.jpa.domain.Specification;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository specRepo;

    @Mock
    private EmployeeRepositoryHQL hqlRepo;

    @Mock
    private EmployeeRepositoryNative nativeRepo;

    @InjectMocks
    private EmployeeServiceImpl service;

    private AutoCloseable closeable;

    @BeforeEach
    void setUp() {
        closeable = MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    void tearDown() throws Exception {
        closeable.close();
    }

    // ---------- CREATE ----------

    @Test
    void createEmployeeBasic_shouldSaveSuccessfully() {
        EmployeeCreateDTO dto = new EmployeeCreateDTO("John",null,"john@example.com",null,null);
        EmployeeEntity saved = new EmployeeEntity();
        saved.setId(1L);
        saved.setFirstName("John");
        saved.setEmail("john@example.com");

        when(specRepo.save(any(EmployeeEntity.class))).thenReturn(saved);

        EmployeeResponseDTO result = service.createEmployeeBasic(dto);

        assertNotNull(result);
        assertEquals("john@example.com", result.getEmail());
        verify(specRepo, times(1)).save(any(EmployeeEntity.class));
    }

    @Test
    void createEmployeeWithPhone_shouldSaveSuccessfully() {
        EmployeeCreateDTOPhn dto = new EmployeeCreateDTOPhn("Jane","jane@example.com", "1234567890");
        EmployeeEntity saved = new EmployeeEntity();
        saved.setId(1L);
        saved.setFirstName("Jane");
        saved.setEmail("jane@example.com");
        saved.setPhone("1234567890");

        when(specRepo.save(any(EmployeeEntity.class))).thenReturn(saved);

        EmployeeResponseDTO result = service.createEmployeeWithPhone(dto);

        assertNotNull(result);
        assertEquals("1234567890", result.getPhone());
        verify(specRepo).save(any(EmployeeEntity.class));
    }

    // ---------- READ (SPEC) ----------

    @Test
    void getEmployeeByEmailUsingSpec_shouldReturnEmployee() {
        EmployeeEntity entity = new EmployeeEntity();
        entity.setEmail("john@example.com");
        entity.setFirstName("John");

        when(specRepo.findOne(any(Specification.class))).thenReturn(Optional.of(entity));

        EmployeeResponseDTO result = service.getEmployeeByEmailUsingSpec("john@example.com");

        assertNotNull(result);
        assertEquals("john@example.com", result.getEmail());
        verify(specRepo).findOne(any(Specification.class));
    }

    @Test
    void getEmployeeByEmailUsingSpec_shouldThrowWhenNotFound() {
        when(specRepo.findOne(any(Specification.class))).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> service.getEmployeeByEmailUsingSpec("notfound@example.com"));
    }

    // ---------- READ (HQL + SQL) ----------

    @Test
    void getEmployeeByEmailUsingHql_shouldReturnEmployee() {
        EmployeeEntity e = new EmployeeEntity();
        e.setEmail("uma@gmail.com");
        when(hqlRepo.findByEmailHQL("uma@gmail.com")).thenReturn(Optional.of(e));

        EmployeeResponseDTO result = service.getEmployeeByEmailUsingHql("uma@gmail.com");
        assertEquals("uma@gmail.com", result.getEmail());
    }

    @Test
    void getEmployeeByEmailUsingSql_shouldReturnEmployee() {
        EmployeeEntity e = new EmployeeEntity();
        e.setEmail("sql@example.com");
        when(nativeRepo.findByEmailNative("sql@example.com")).thenReturn(Optional.of(e));

        EmployeeResponseDTO result = service.getEmployeeByEmailUsingSql("sql@example.com");
        assertEquals("sql@example.com", result.getEmail());
    }

    // ---------- UPDATE ----------

    @Test
    void updateEmployeeDetails_shouldUpdateAndReturn() {
        String email = "update@example.com";
        EmployeeEntity existing = new EmployeeEntity();
        existing.setEmail(email);

        EmployeeUpdateDTO dto = new EmployeeUpdateDTO("Doe", "12345", "Hyderabad");

        when(specRepo.findOne(any(Specification.class))).thenReturn(Optional.of(existing));
        when(specRepo.save(any(EmployeeEntity.class))).thenAnswer(i -> i.getArgument(0));

        EmployeeResponseDTO result = service.updateEmployeeDetails(email, dto);

        assertEquals("Doe", result.getLastName());
        assertEquals("12345", result.getPhone());
        assertEquals("Hyderabad", result.getAddress());
        verify(specRepo).save(any(EmployeeEntity.class));
    }

    @Test
    void updateEmployeePhoneOnly_shouldUpdateAndReturn() {
        String email = "patch@example.com";
        EmployeeEntity existing = new EmployeeEntity();
        existing.setEmail(email);
        existing.setPhone("oldPhone");

        when(specRepo.findOne(any(Specification.class))).thenReturn(Optional.of(existing));
        when(specRepo.save(any(EmployeeEntity.class))).thenReturn(existing);

        EmployeeResponseDTO result = service.updateEmployeePhoneOnly(email, "newPhone");

        assertEquals("newPhone", result.getPhone());
        verify(specRepo).save(any(EmployeeEntity.class));
    }

    @Test
    void updateEmployeePhoneOnly_shouldThrowIfNotFound() {
        when(specRepo.findOne(any(Specification.class))).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class,
                () -> service.updateEmployeePhoneOnly("missing@example.com", "99999"));
    }

    // ---------- DELETE ----------

    @Test
    void deleteEmployeeByEmail_shouldDeleteSuccessfully() {
        EmployeeEntity e = new EmployeeEntity();
        e.setEmail("del@example.com");

        when(specRepo.findOne(any(Specification.class))).thenReturn(Optional.of(e));

        service.deleteEmployeeByEmail("del@example.com");

        verify(specRepo).delete(e);
    }

    @Test
    void deleteEmployeeByEmail_shouldThrowIfNotFound() {
        when(specRepo.findOne(any(Specification.class))).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class,
                () -> service.deleteEmployeeByEmail("missing@example.com"));
    }
}
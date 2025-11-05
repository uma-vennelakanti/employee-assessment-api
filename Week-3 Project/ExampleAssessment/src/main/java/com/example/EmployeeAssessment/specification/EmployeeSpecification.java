package com.example.EmployeeAssessment.specification;
import com.example.EmployeeAssessment.entity.EmployeeEntity;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public final class EmployeeSpecification {

    private EmployeeSpecification() {
    }

    public static Specification<EmployeeEntity> hasEmail(String email) {
        return (root, query, cb) -> {
            if (email == null || email.trim().isEmpty()) {
                return cb.conjunction();
            }
            return cb.equal(cb.lower(root.get("email")), email.trim().toLowerCase());
        };
    }

    public static Specification<EmployeeEntity> nameContains(String name) {
        return (root, query, cb) -> {
            if (name == null || name.trim().isEmpty()) {
                return cb.conjunction();
            }
            String pattern = "%" + name.trim().toLowerCase() + "%";
            Predicate firstNameLike = cb.like(cb.lower(root.get("firstName")), pattern);
            Predicate lastNameLike = cb.like(cb.lower(root.get("lastName")), pattern);
            return cb.or(firstNameLike, lastNameLike);
        };
    }

    public static Specification<EmployeeEntity> phoneContains(String phone) {
        return (root, query, cb) -> {
            if (phone == null || phone.trim().isEmpty()) {
                return cb.conjunction();
            }
            String pattern = "%" + phone.trim() + "%";
            return cb.like(root.get(phone), pattern);
        };
    }

    public static Specification<EmployeeEntity> addressContains(String address) {
        return (root, query, cb) -> {
            if (address == null || address.trim().isEmpty()) {
                return cb.conjunction();
            }
            String pattern = "%" + address.trim().toLowerCase() + "%";
            return cb.like(cb.lower(root.get("address")), pattern);
        };
    }
}
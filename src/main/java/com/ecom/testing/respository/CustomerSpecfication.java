package com.ecom.testing.respository;

import com.ecom.testing.model.Customer;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public class CustomerSpecfication {

    public static Specification<Customer> hasEmail(String email) {
        return (root, query, builder) ->
                builder.like(builder.lower(root.get("email")), "%" + email.toLowerCase() + "%");
    }

    public static Specification<Customer> hasUserName(String username) {
        return (root, query, builder) ->
                builder.like(builder.lower(root.get("user_name")), "%" + username.toLowerCase() + "%");
    }

    public static Specification<Customer> createdBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return (root, query, builder) -> {
            if (startDate != null && endDate != null) {
                return builder.between(root.get("createdAt"), startDate, endDate);
            } else if (startDate != null) {
                return builder.greaterThanOrEqualTo(root.get("createdAt"), startDate);
            } else if (endDate != null) {
                return builder.lessThanOrEqualTo(root.get("createdAt"), endDate);
            } else {
                return builder.conjunction(); // no filter
            }
        };
    }

    public static Specification<Customer> hasStatus(String status) {
        return (root, query, builder) ->
                builder.equal(root.get("status"),status);
    }

}

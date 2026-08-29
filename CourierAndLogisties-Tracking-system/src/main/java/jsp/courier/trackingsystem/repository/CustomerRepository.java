package jsp.courier.trackingsystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.courier.trackingsystem.entity.Customer;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    // Get Customer By Email
    Optional<Customer> findByEmail(String email);

    // Get Customer By Contact
    Optional<Customer> findByPhone(String phone);
}



















//import org.springframework.data.jpa.repository.JpaRepository;
//
//import jsp.courier.trackingsystem.entity.Customer;
//
//public interface CustomerRepository extends JpaRepository<Customer, Long> {
//
//}
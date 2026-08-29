package jsp.courier.trackingsystem.service;


import java.util.List;

import org.springframework.data.domain.Page;

import jsp.courier.trackingsystem.entity.Customer;

public interface CustomerService {

    // Create
    Customer createCustomer(Customer customer);

    // Get All
    List<Customer> getAllCustomers();

    // Get By ID
    Customer getCustomerById(Long id);

    // Get By Email
    Customer getCustomerByEmail(String email);

    // Get By Contact
    Customer getCustomerByPhone(String phone);

    // Update
    Customer updateCustomer(Long id, Customer customer);

    // Delete
    void deleteCustomer(Long id);

    // Pagination + Sorting
    Page<Customer> getCustomersWithPaginationAndSorting(
            int page,
            int size,
            String sortBy,
            String direction);
}













//import java.util.List;
//
//import jsp.courier.trackingsystem.entity.Customer;
//
//public interface CustomerService {
//
//	Customer createCustomer(Customer customer);
//
//    Customer getCustomerById(Long id);
//
//    List<Customer> getAllCustomers();
//
//    Customer updateCustomer(Long id, Customer customer);
//
//    void deleteCustomer(Long id);
//}
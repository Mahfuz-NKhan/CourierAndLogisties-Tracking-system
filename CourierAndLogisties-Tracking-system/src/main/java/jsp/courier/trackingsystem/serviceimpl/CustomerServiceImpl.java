package jsp.courier.trackingsystem.serviceimpl;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jsp.courier.trackingsystem.entity.Customer;
import jsp.courier.trackingsystem.repository.CustomerRepository;
import jsp.courier.trackingsystem.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(
            CustomerRepository customerRepository) {

        this.customerRepository = customerRepository;
    }

    // 1. Create Customer
    @Override
    public Customer createCustomer(Customer customer) {

        return customerRepository.save(customer);
    }

    // 2. Get All Customers
    @Override
    public List<Customer> getAllCustomers() {

        return customerRepository.findAll();
    }

    // 3. Get Customer By ID
    @Override
    public Customer getCustomerById(Long id) {

        return customerRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Customer not found with id: " + id
                    )
                );
    }

    // 4. Get Customer By Email
    @Override
    public Customer getCustomerByEmail(String email) {

        return customerRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Customer not found with email: " + email
                    )
                );
    }

    // 5. Get Customer By Phone
    @Override
    public Customer getCustomerByPhone(String phone) {

        return customerRepository.findByPhone(phone)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Customer not found with phone: " + phone
                    )
                );
    }

    // 6. Update Customer
    @Override
    public Customer updateCustomer(
            Long id,
            Customer customer) {

        Customer existingCustomer =
                getCustomerById(id);

        existingCustomer.setName(customer.getName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPhone(customer.getPhone());
        existingCustomer.setAddress(customer.getAddress());

        return customerRepository.save(existingCustomer);
    }

    // 7. Delete Customer
    @Override
    public void deleteCustomer(Long id) {

        Customer existingCustomer =
                getCustomerById(id);

        customerRepository.delete(existingCustomer);
    }

    // 8. Pagination + Sorting
    @Override
    public Page<Customer>
    getCustomersWithPaginationAndSorting(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort;

        if (direction.equalsIgnoreCase("desc")) {

            sort = Sort.by(sortBy).descending();

        } else {

            sort = Sort.by(sortBy).ascending();
        }

        Pageable pageable =
                PageRequest.of(page, size, sort);

        return customerRepository.findAll(pageable);
    }
}
















//import java.util.List;
//
//import org.springframework.stereotype.Service;
//
//import jsp.courier.trackingsystem.entity.Customer;
//import jsp.courier.trackingsystem.repository.CustomerRepository;
//import jsp.courier.trackingsystem.service.CustomerService;
//
//@Service
//public class CustomerServiceImpl implements CustomerService {
//
//    private final CustomerRepository customerRepository;
//
//    public CustomerServiceImpl(CustomerRepository customerRepository) {
//        this.customerRepository = customerRepository;
//    }
//
//    @Override
//    public Customer createCustomer(Customer customer) {
//        return customerRepository.save(customer);
//    }
//
//    @Override
//    public Customer getCustomerById(Long id) {
//        return customerRepository.findById(id)
//                .orElseThrow(() ->
//                    new RuntimeException("Customer not found with id: " + id));
//    }
//
//    @Override
//    public List<Customer> getAllCustomers() {
//        return customerRepository.findAll();
//    }
//
//    @Override
//    public Customer updateCustomer(Long id, Customer customer) {
//
//        Customer existingCustomer = getCustomerById(id);
//
//        existingCustomer.setName(customer.getName());
//        existingCustomer.setEmail(customer.getEmail());
//        existingCustomer.setPhone(customer.getPhone());
//        existingCustomer.setAddress(customer.getAddress());
//
//        return customerRepository.save(existingCustomer);
//    }
//
//    @Override
//    public void deleteCustomer(Long id) {
//        Customer customer = getCustomerById(id);
//        customerRepository.delete(customer);
//    }
//}
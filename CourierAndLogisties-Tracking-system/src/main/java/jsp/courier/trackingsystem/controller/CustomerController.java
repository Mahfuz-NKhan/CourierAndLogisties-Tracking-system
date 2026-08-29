package jsp.courier.trackingsystem.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.courier.trackingsystem.entity.Customer;
import jsp.courier.trackingsystem.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(
            CustomerService customerService) {

        this.customerService = customerService;
    }

    // =====================================================
    // 1. Create Customer
    // =====================================================

    @PostMapping
    public ResponseEntity<Customer> createCustomer(
            @RequestBody Customer customer) {

        Customer savedCustomer =
                customerService.createCustomer(customer);

        return new ResponseEntity<>(
                savedCustomer,
                HttpStatus.CREATED
        );
    }

    // =====================================================
    // 2. Get All Customers
    // =====================================================

    @GetMapping
    public ResponseEntity<List<Customer>>
    getAllCustomers() {

        return ResponseEntity.ok(
                customerService.getAllCustomers()
        );
    }

    // =====================================================
    // 3. Get Customer By ID
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<Customer>
    getCustomerById(@PathVariable Long id) {

        return ResponseEntity.ok(
                customerService.getCustomerById(id)
        );
    }

    // =====================================================
    // 4. Get Customer By Email
    // =====================================================

    @GetMapping("/email/{email}")
    public ResponseEntity<Customer>
    getCustomerByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                customerService.getCustomerByEmail(email)
        );
    }

    // =====================================================
    // 5. Get Customer By Contact
    // =====================================================

    @GetMapping("/phone/{phone}")
    public ResponseEntity<Customer>
    getCustomerByPhone(
            @PathVariable String phone) {

        return ResponseEntity.ok(
                customerService.getCustomerByPhone(phone)
        );
    }

    // =====================================================
    // 6. Pagination + Sorting
    // =====================================================

    @GetMapping("/page")
    public ResponseEntity<Page<Customer>>
    getCustomersWithPaginationAndSorting(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String direction) {

        return ResponseEntity.ok(
                customerService
                    .getCustomersWithPaginationAndSorting(
                        page,
                        size,
                        sortBy,
                        direction
                    )
        );
    }

    // =====================================================
    // 7. Update Customer
    // =====================================================

    @PutMapping("/{id}")
    public ResponseEntity<Customer>
    updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer customer) {

        return ResponseEntity.ok(
                customerService.updateCustomer(
                        id,
                        customer
                )
        );
    }

    // =====================================================
    // 8. Delete Customer
    // =====================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.noContent().build();
    }
}

























//import java.util.List;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import jsp.courier.trackingsystem.entity.Customer;
//import jsp.courier.trackingsystem.service.CustomerService;
//
//@RestController
//@RequestMapping("/api/customers")
//public class CustomerController {
//
//    private final CustomerService customerService;
//
//    public CustomerController(CustomerService customerService) {
//        this.customerService = customerService;
//    }
//
//    // Create Customer
//    @PostMapping
//    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
//
//        Customer savedCustomer =customerService.createCustomer(customer);
//
//        return new ResponseEntity<>(savedCustomer,HttpStatus.CREATED);
//    }
//
//    // Get All Customers
//    @GetMapping
//    public ResponseEntity<List<Customer>> getAllCustomers() {
//
//        return ResponseEntity.ok(customerService.getAllCustomers());
//    }
//    // Get Customer By ID
//    @GetMapping("/{id}")
//    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
//
//        return ResponseEntity.ok(customerService.getCustomerById(id));
//    }
//
//    // Update Customer
//    @PutMapping("/{id}")
//    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
//        return ResponseEntity.ok(customerService.updateCustomer(id, customer));
//    }
//
//    // Delete Customer
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
//
//           customerService.deleteCustomer(id);
//
//        return ResponseEntity.noContent().build();
//    }
//}
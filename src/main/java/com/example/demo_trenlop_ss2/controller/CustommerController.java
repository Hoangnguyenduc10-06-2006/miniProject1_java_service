package com.example.demo_trenlop_ss2.controller;

import com.example.demo_trenlop_ss2.model.dto.response.ApiDataResponse;
import com.example.demo_trenlop_ss2.model.entity.Customer;
import com.example.demo_trenlop_ss2.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustommerController {

    @Autowired
    private CustomerService customerService;
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Customer>>> getAllCustomers() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "lấy dữ liệu thành công",
                customerService.getAll(),
                HttpStatus.OK
        ),HttpStatus.OK);
    }

    @PostMapping
    public  ResponseEntity<ApiDataResponse<Customer>> addCustomer(@RequestBody Customer customer) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "thêm dữ liệu thành công",
                customerService.addCustomer(customer),
                HttpStatus.CREATED
        ),HttpStatus.CREATED
        );
    }

    @PutMapping("/{customerId}")
    public  ResponseEntity<ApiDataResponse<Customer>> updateCustomer(@PathVariable Long customerId,@RequestBody Customer customer) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "update thanh cong",
                customerService.updateCustomer(customerId,customer),HttpStatus.OK
        ),HttpStatus.OK);
    }

    @GetMapping("customerId")
    public ResponseEntity<ApiDataResponse<Customer>> getAllCustomers(@PathVariable Long customerId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "thành công",
                customerService.findById(customerId),
                HttpStatus.OK
        ),HttpStatus.OK);

    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<ApiDataResponse<Boolean>> deleteCustomer(@PathVariable Long customerId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "xóa thành công",
                customerService.deleteCustomer(customerId),
                HttpStatus.OK
        ),HttpStatus.OK);
    }

    @GetMapping("/by-name/{customerId}")
    public ResponseEntity<ApiDataResponse<List<Customer>>> getAllCustomers(@PathVariable String customerId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "thành công",
                customerService.findAllByName(customerId),
                HttpStatus.OK
        ),HttpStatus.OK);

    }
}

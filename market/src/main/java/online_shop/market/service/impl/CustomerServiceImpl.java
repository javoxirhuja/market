package online_shop.market.service.impl;


import lombok.RequiredArgsConstructor;
import online_shop.market.dto.customer.CustomerCreateRequest;
import online_shop.market.dto.customer.CustomerResponse;
import online_shop.market.dto.customer.CustomerUpdateRequest;
import online_shop.market.entity.user.Customer;
import online_shop.market.handler.CustomNotFoundException;
import online_shop.market.helper.ValidString;
import online_shop.market.repository.CustomerRepository;
import online_shop.market.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse newCustomer(CustomerCreateRequest request) {
        Customer customer = new Customer();
        customer.setFio(request.getFio().toUpperCase());
        customer.setPhone(request.getPhone());

        if (ValidString.check(request.getDescription())){
            customer.setDescription(request.getDescription());
        }
        return this.getCustomer(customer);

    }

    @Override
    public void updateCustomer(CustomerUpdateRequest request) {
        Optional<Customer> optionalCustomer = customerRepository.findById(request.getId());
        if (optionalCustomer.isEmpty()){
            throw new CustomNotFoundException("Customer not founded ");
        }
        Customer customer = optionalCustomer.get();
        customer.setFio(request.getFio().toUpperCase());
        customer.setPhone(request.getPhone());

        if (ValidString.check(customer.getDescription())){
            customer.setDescription(request.getDescription());
        }

        customerRepository.save(customer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        return List.of();
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);
        if (optionalCustomer.isEmpty()){
            throw new CustomNotFoundException("Customer not founded ");
        }
        return this.getCustomer(optionalCustomer.get());
    }

    @Override
    public void deleteCustomer(Long id) {

    }

    private CustomerResponse getCustomer(Customer customer){
        return CustomerResponse.builder()
                .id(customer.getId())
                .fio(customer.getFio())
                .phone(customer.getPhone())
                .description(customer.getDescription())
                .build();
    }
}

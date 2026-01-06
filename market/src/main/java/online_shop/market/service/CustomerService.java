package online_shop.market.service;

import online_shop.market.dto.customer.CustomerCreateRequest;
import online_shop.market.dto.customer.CustomerResponse;
import online_shop.market.dto.customer.CustomerUpdateRequest;

import java.util.List;

public interface CustomerService {
    CustomerResponse newCustomer(CustomerCreateRequest request);
    void updateCustomer(CustomerUpdateRequest request);
    List<CustomerResponse> getAllCustomers();
    CustomerResponse getCustomerById(Long id);
    void deleteCustomer(Long id);
}

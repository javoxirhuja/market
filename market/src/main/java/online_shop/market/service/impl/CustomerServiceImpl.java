package online_shop.market.service.impl;


import lombok.RequiredArgsConstructor;
import online_shop.market.dto.customer.CustomerCreateRequest;
import online_shop.market.dto.customer.CustomerResponse;
import online_shop.market.dto.customer.CustomerUpdateRequest;
import online_shop.market.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    @Override
    public CustomerResponse newCustomer(CustomerCreateRequest request) {
        return null;
    }

    @Override
    public void updateCustomer(CustomerUpdateRequest request) {

    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        return List.of();
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        return null;
    }

    @Override
    public void deleteCustomer(Long id) {

    }
}

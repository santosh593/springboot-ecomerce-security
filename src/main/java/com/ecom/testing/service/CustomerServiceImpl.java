package com.ecom.testing.service;

import com.ecom.testing.dto.CustomerRequestDTO;
import com.ecom.testing.dto.CustomerResponseDTO;
import com.ecom.testing.dto.LoginDTO;
import com.ecom.testing.dto.LoginResponseDTO;
import com.ecom.testing.model.Customer;
import com.ecom.testing.model.CustomerRole;
import com.ecom.testing.model.Roles;
import com.ecom.testing.respository.CustomerRepository;
import com.ecom.testing.respository.CustomerSpecfication;
import com.ecom.testing.respository.RoleRespository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService{
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private RoleRespository roleRespository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    @Override
    public CustomerResponseDTO register(CustomerRequestDTO customerRequestDTO) {

        Customer checkUserName = customerRepository.findByUserName(customerRequestDTO.getUserName());
        if(checkUserName != null){
            throw new RuntimeException("username is already exist");
        }
        Customer customer = new Customer();
        customer.setFirstName(customerRequestDTO.getFirstName());
        customer.setLastName(customerRequestDTO.getLastName());
        customer.setUserName(customerRequestDTO.getUserName());
        customer.setEmail(customerRequestDTO.getEmail());
        customer.setPassword(encoder.encode(customerRequestDTO.getPassword()));

        Set<Roles> roles = customerRequestDTO.getRoles().stream()
                .map(role -> {
                    CustomerRole enumRole = CustomerRole.valueOf(role); // Converts "ADMINUSER" to CustomerRole.ADMINUSER
                    return roleRespository.findByRoleName(enumRole)
                            .orElseThrow(() -> new RuntimeException("Role name does not exist: " + role));
                })
                .collect(Collectors.toSet());
        customer.setRoles(roles);
        Customer saveData = customerRepository.save(customer);
        return modelMapper.map(saveData,CustomerResponseDTO.class);
    }

    @Override
    public LoginResponseDTO login(LoginDTO loginDTO) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getUserName(),loginDTO.getPassword()));
       if(authentication.isAuthenticated()){
           Customer customer = customerRepository.findByUserName(loginDTO.getUserName());
          String token = jwtService.generateToken(loginDTO.getUserName());
          LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
          loginResponseDTO.setUserName(loginDTO.getUserName());
          loginResponseDTO.setToken(token);
          loginResponseDTO.setRoles(customer.getRoles());
          return loginResponseDTO;
       }else{
           throw new RuntimeException("Username or passwor is invalid");
       }
    }

    @Override
    public CustomerResponseDTO getAllCustomer(String username, String email, LocalDateTime startDate, LocalDateTime endDate, String status, Integer page, Integer pageSize)
    {
        Pageable pageable = PageRequest.of(page, pageSize);
        Specification<Customer> spec = Specification.where(null);
        if(username!=null){
            spec = spec.and(CustomerSpecfication.hasUserName(username));
        }

        if(email!=null){
            spec = spec.and(CustomerSpecfication.hasEmail(email));
        }

        if(startDate!=null || endDate!=null){
            spec = spec.and(CustomerSpecfication.createdBetween(startDate,endDate));
        }

        if(status!=null){
            spec = spec.and(CustomerSpecfication.hasStatus(status));
        }
        Page<Customer> pageCustomer = customerRepository.findAll(spec,pageable);
        List<Customer> customerList = pageCustomer.getContent();
        List<CustomerRequestDTO> customerData = customerList.stream().map(customer->{
            return modelMapper.map(customer,CustomerRequestDTO.class);
        }).toList();

        CustomerResponseDTO customerResponse = new CustomerResponseDTO();
        customerResponse.setContent(customerData);
        customerResponse.setPageNumber(pageCustomer.getNumber());
        customerResponse.setPageSize(pageCustomer.getSize());
        customerResponse.setTotalElements(pageCustomer.getTotalElements());
        customerResponse.setTotalPages(pageCustomer.getTotalPages());
        customerResponse.setLastPage(pageCustomer.isLast());
        return customerResponse;
    }

    @Override
    public Customer deleteCustomer(Long id) {
        return null;
    }

    @Override
    public Customer updateCustomer(CustomerRequestDTO customerRequestDTO, Long id) {
        return null;
    }
}

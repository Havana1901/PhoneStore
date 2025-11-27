package com.example.phonestore.service;

import com.example.phonestore.model.Role;
import com.example.phonestore.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<Role> getRole(){
       return this.roleRepository.findAll();
    }

}

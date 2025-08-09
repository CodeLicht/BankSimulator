package com.example.banksim.model;

import com.example.banksim.repository.Bills;
import com.example.banksim.repository.BillsRepository;
import com.example.banksim.repository.UserRoles;
import com.example.banksim.repository.UserRolesRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRolesRepository repository;
    private final BillsRepository billsRepository;

    public DataInitializer(UserRolesRepository repository,BillsRepository billsRepository) {
        this.repository = repository;
        this.billsRepository = billsRepository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() < 2) {
            UserRoles admin = new UserRoles();
            admin.setId(1L);
            admin.setRole("ADMIN");
            UserRoles user = new UserRoles();
            user.setId(1L);
            user.setRole("USER");

            Bills defaultBill = new Bills(0L,"0","0000-0000-0000-0000","000","0000-0000-0000-0001","001","0000-0000-0000-0002","002");


            billsRepository.save(defaultBill);
            repository.save(admin);
            repository.save(user);
        }
    }

}

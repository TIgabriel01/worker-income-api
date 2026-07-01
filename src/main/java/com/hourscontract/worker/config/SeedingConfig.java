package com.hourscontract.worker.config;

import com.hourscontract.worker.entities.Department;
import com.hourscontract.worker.entities.HourContract;
import com.hourscontract.worker.entities.Worker;
import com.hourscontract.worker.entities.WorkerLevel;
import com.hourscontract.worker.repositories.DepartmentRepository;
import com.hourscontract.worker.repositories.WorkerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Configuration
public class SeedingConfig implements CommandLineRunner {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private WorkerRepository workerRepository;

    @Transactional
    @Override
    public void run(String... args) throws Exception {
        
        Department dptm = new Department("TI");

        dptm = departmentRepository.save(dptm);

        Worker worker = new Worker("Gabriel", WorkerLevel.JUNIOR, dptm, 1200);

        worker = workerRepository.save(worker);

        HourContract contract1 = new HourContract(LocalDate.of(2020, 2, 17), 50, 10);
        HourContract contract2 = new HourContract(LocalDate.of(2020, 2, 17), 70, 15);

        worker.addContract(contract1);
        worker.addContract(contract2);
        
        workerRepository.save(worker);


    }

}

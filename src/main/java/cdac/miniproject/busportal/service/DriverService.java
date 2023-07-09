package cdac.miniproject.busportal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cdac.miniproject.busportal.entity.Bus;
import cdac.miniproject.busportal.entity.Driver;
import cdac.miniproject.busportal.repository.DriverRepository;

@Service
public class DriverService {

	@Autowired
	private DriverRepository driverRepo;
	
	public void add(Driver d) {
		driverRepo.save(d);
	}

	public List<Driver> getAllDrivers() {
		return driverRepo.findAll();
	}

//	public void update(Driver d) {
//		System.out.println(d.getDriver_id());
//		driverRepo.updateDriverDetails(d.getDriver_id(), d.getDriverName(), d.getDriverNumber(), d.getLicense(), d.getDriverAge(), d.getBus());
//	}

	public void update(Driver updatedDriver) {
	    Optional<Driver> existingDriver = driverRepo.findById(updatedDriver.getDriver_id());
	    if (existingDriver.isPresent()) {
	        Driver driver = existingDriver.get();
	        driver.setDriverName(updatedDriver.getDriverName());
	        driver.setDriverNumber(updatedDriver.getDriverNumber());
	        driver.setLicense(updatedDriver.getLicense());
	        driver.setDriverAge(updatedDriver.getDriverAge());
	        driver.setBus(updatedDriver.getBus());
	        driverRepo.save(driver);
	    } else {
	        throw new IllegalArgumentException("Driver not found with ID: " + updatedDriver.getDriver_id());
	    }
	}

}

package cdac.miniproject.busportal.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cdac.miniproject.busportal.entity.Bus;
import cdac.miniproject.busportal.entity.Driver;
import cdac.miniproject.busportal.repository.BusRepository;

@Service
public class BusService {

	@Autowired
	private BusRepository busRepo;
	
	public void add(Bus bus) {
		busRepo.save(bus);
	}
	
	public Bus getBus(int id) {
		return busRepo.getById(id);
	}

	public List<Bus> getAllBus() {
		return busRepo.findAll();
	}

	public String update(Bus updatedBus) {
		Optional<Bus> existingBus = busRepo.findById(updatedBus.getBus_id());
	    if (existingBus.isPresent()) {
	        Bus bus = existingBus.get();
	        bus.setVehicleNumber(updatedBus.getVehicleNumber());;
	        bus.setSource(updatedBus.getSource());
	        bus.setFees(updatedBus.getFees());
	        bus.setSeatCapacity(updatedBus.getSeatCapacity());
	        busRepo.save(bus);
	    } else {
	        throw new IllegalArgumentException("Bus not found with ID: " + updatedBus.getBus_id());
	    }
		return null;
	}
}

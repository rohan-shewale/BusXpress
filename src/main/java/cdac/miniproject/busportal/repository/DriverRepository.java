package cdac.miniproject.busportal.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import cdac.miniproject.busportal.entity.Bus;
import cdac.miniproject.busportal.entity.Driver;

public interface DriverRepository extends JpaRepository<Driver, Integer>{

}

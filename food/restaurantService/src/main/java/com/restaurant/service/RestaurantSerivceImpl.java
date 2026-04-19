package com.restaurant.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restaurant.entity.Restaurant;
import com.restaurant.repo.RestaurantRepository;

@Service
public class RestaurantSerivceImpl implements RestaurantService {

	@Autowired
	private RestaurantRepository restRepo;

	@Override
	public Restaurant registerRestaurant(Restaurant addRestaurant) {
		return restRepo.save(addRestaurant);
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		return restRepo.findAll();
	}

	@Override
	public Restaurant getRestaurantById(Long id) {
		return restRepo.findById(id).orElseThrow(() -> new RuntimeException("Restaurant Not Found with id " + id));
	}

	@Override
	public List<Restaurant> getByLocation(String location) {
		List<Restaurant> restaurants = restRepo.findByLocation(location);
		if (restaurants.isEmpty()) {
			throw new RuntimeException("No restaurants found in location: " + location);
		}
		return restaurants;
	}

	@Override
	public Restaurant updateRestaurantStatus(Long id, boolean open) {
		Restaurant restaurant = restRepo.findById(id).orElseThrow(() -> new RuntimeException("Restaurant not found"));
		restaurant.setOpen(open);
		return restRepo.save(restaurant);
	}

	@Override
	public Restaurant updateRating(Long id, double rating) {
		if (rating < 0 || rating > 5) {
			throw new RuntimeException("Rating must be between 0 and 5");
		}
		Restaurant restaurant = restRepo.findById(id).orElseThrow(() -> new RuntimeException("Restaurant not found"));
		restaurant.setRating(rating);
		return restRepo.save(restaurant);
	}

	@Override
	public Restaurant updateNumber(Long id, String mobileNumber) {
		Restaurant restaurant = restRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));

		if (mobileNumber == null || mobileNumber.trim().isEmpty()) {
			throw new RuntimeException("Mobile number cannot be empty");
		}

		if (mobileNumber == null || !mobileNumber.matches("^[6-9]\\d{9}$")) {
			throw new RuntimeException("Invalid mobile number. Enter a valid 10-digit number");
		}

		restaurant.setMobileNumber(mobileNumber);
		return restRepo.save(restaurant);
	}

	@Override
	public void deleteRestaurant(Long id) {
		Restaurant restaurant = restRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
		restRepo.delete(restaurant);
	}

}

package com.restaurant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.entity.Restaurant;
import com.restaurant.service.RestaurantService;

@RestController
@RequestMapping("/api/restaurant")
public class RestaurantController {

	@Autowired
	private RestaurantService restaurantService;

	@PostMapping("/register") // -> register new restaurants
	public Restaurant registerRestaurant(@RequestBody Restaurant addRestaurant) {
		return restaurantService.registerRestaurant(addRestaurant);

	}

	@GetMapping
	public List<Restaurant> getAllRestaurants() {
		return restaurantService.getAllRestaurants();
	}

	@GetMapping("/{id}")
	public Restaurant getRestaurantById(@PathVariable Long id) {
		return restaurantService.getRestaurantById(id);
	}

	@GetMapping("/location/{location}")
	public List<Restaurant> getByLocation(@PathVariable String location) {
		return restaurantService.getByLocation(location);
	}

	@PatchMapping("{id}/status")
	public Restaurant updateRestaurantStatus(@PathVariable Long id, @RequestParam boolean open) {
		return restaurantService.updateRestaurantStatus(id, open);
	}

	@PatchMapping("{id}/rating")
	public Restaurant updateRestaurantRating(@PathVariable Long id, @RequestParam double rating) {
		return restaurantService.updateRating(id, rating);
	}

	@PatchMapping("{id}/mobileNumber")
	public Restaurant updateNumber(@PathVariable Long id, @RequestParam String mobileNumber) {
		return restaurantService.updateNumber(id, mobileNumber);
	}

	@DeleteMapping("/{id}")
	public String deleteRestaurant(@PathVariable Long id) {
		restaurantService.deleteRestaurant(id);
		return "restaurant deleted successfully";
	}
}

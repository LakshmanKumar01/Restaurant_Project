package com.restaurant.service;

import java.util.List;

import com.restaurant.entity.Restaurant;

public interface RestaurantService {

	Restaurant registerRestaurant(Restaurant addRestaurant);

	List<Restaurant> getAllRestaurants();

	Restaurant getRestaurantById(Long id);

	List<Restaurant> getByLocation(String location);

	Restaurant updateRestaurantStatus(Long id, boolean open);

	Restaurant updateRating(Long id, double rating);

	Restaurant updateNumber(Long id, String mobileNumber);

	void deleteRestaurant(Long id);


}

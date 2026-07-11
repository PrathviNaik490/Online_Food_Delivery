package com.OnlineFoodDelivery.dao;

import java.util.List;
import com.OnlineFoodDelivery.model.Menu;

public interface MenuDAO {

    List<Menu> getMenuByRestaurantId(int restaurantId);

}
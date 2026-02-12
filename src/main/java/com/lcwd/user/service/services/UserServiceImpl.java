package com.lcwd.user.service.services;

import com.lcwd.user.service.entities.Hotel;
import com.lcwd.user.service.entities.Rating;
import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.exceptions.ResourceNotFoundException;
import com.lcwd.user.service.external.services.HotelService;
import com.lcwd.user.service.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl  implements UserService{

    @Autowired
    UserRepository userRepository;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private HotelService  hotelService;

    private Logger logger=  LoggerFactory.getLogger(UserServiceImpl .class);


    @Override
    public User saveUser(User user) {
        String randomUserId= UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(String id) {
        User user= (User)userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("user given id is not present in the DATABASE"+" "+id));
        // fetch rating of the user from the ratingService

      Rating[] Object= restTemplate.getForObject("http://RATING_SERVICE/ratings/users/"+user.getUserId(),Rating[].class);
        logger.info("{}",Object);
        List<Rating> foObject=Arrays.stream(Object).toList();

         List<Rating> hotelList=foObject.stream().map(rating -> {
           //api call at hotels
           //  ResponseEntity<Hotel> forEnitity=restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(), Hotel.class);
              Hotel hotel=hotelService.getHotel(rating.getHotelId());
           //   logger.info("response status code:{}",forEnitity.getStatusCode());
              rating.setHotel(hotel);
              return rating;
         }).collect(Collectors.toList()  );
        user.setRatings(foObject);
  return user;

    }
}

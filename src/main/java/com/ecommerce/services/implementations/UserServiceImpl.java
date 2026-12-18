package com.ecommerce.services.implementations;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.dtos.input.UserReq;
import com.ecommerce.dtos.output.MeDTO;
import com.ecommerce.dtos.output.UserDTO;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.mappers.UserMap;
import com.ecommerce.models.Cart;
import com.ecommerce.models.CartItem;
import com.ecommerce.models.User;
import com.ecommerce.repositories.IUserRepository;
import com.ecommerce.services.interfaces.IUserServices;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements IUserServices{
	
	private final IUserRepository userR;
	private final PasswordEncoder encoder;
	

	@Override
	@Transactional
	public UserDTO register(UserReq req) throws Exception {
		
		if (userR.existsByEmail(req.getEmail()) || userR.existsByUserName(req.getUserName())) {
			throw new EcommerceException("Email o Username già esistente");
		}
		
		User user = new User();
		user.setUserName(req.getUserName());
		user.setEmail(req.getEmail());
		user.setPassword(encoder.encode(req.getPassword())); 
		user.setBirthDate(req.getBirthDate());
		
		Cart cart = new Cart();
		cart.setUser(user);
		user.setCart(cart);
		
		User savedUser = userR.save(user);
		
		return UserMap.buildUserDto(savedUser);
		
	}

	@Override
	@Transactional
	public UserDTO update(UserReq req, Integer userID) throws Exception {
		
		User user = userR.findById(userID)
				.orElseThrow(() -> new EcommerceException("User non trovato"));
		
		if (userR.existsByEmail(req.getEmail()) 
				&& !user.getEmail().equals(req.getEmail())) {
			throw new EcommerceException("Email già esistente");
		}
		
		if (userR.existsByUserName(req.getUserName()) 
				&& !user.getUserName().equals(req.getUserName())) {
			throw new EcommerceException("Username già esistente");
		}
		
		user.setUserName(req.getUserName());
		user.setEmail(req.getEmail());
		user.setBirthDate(req.getBirthDate());
		user.setPassword(encoder.encode(req.getPassword()));		
		
		User updatedUser = userR.save(user);
		
		return UserMap.buildUserDto(updatedUser);
	}			

	@Override
	public void delete(Integer id) throws Exception {
		User user = userR.findById(id)
			.orElseThrow(() -> new EcommerceException("User non trovato"));
		
		user.setActive(false);
		userR.save(user); //soft delete
		
	}
	
	

	@Override
	public List<UserDTO> findAll() throws Exception {
		return userR.findByActiveTrue().stream()
				.map(UserMap::buildUserDto)
				.toList();
	}

	@Override
	public UserDTO findById(Integer id) throws Exception {
		User u = userR.findById(id)
				.orElseThrow(() -> new EcommerceException("Utente non trovato"));
		
		return UserMap.buildUserDto(u);
				
	}

	@Override
	public UserDTO findByUsername(String username) throws Exception {

		    User user = userR.findByUserName(username)
		        .orElseThrow(() -> new EcommerceException("User non trovato"));

		    return UserMap.buildUserDto(user);
	}

	@Override
	public void activate(Integer id) throws Exception {
		 User user = userR.findById(id)
		            .orElseThrow(() -> new EcommerceException("User non trovato"));

		    user.setActive(true);

		    userR.save(user);
		
	}

	@Override
	public MeDTO me(Integer id) throws Exception {
		
		log.debug("login {}", id);
		User u = userR.findById(id)
				.orElseThrow(() -> new EcommerceException("user_invalid_pwd"));
		
		return MeDTO.builder()
				.id(u.getId())
				.userName(u.getUserName())
				.role(u.getRole().toString())
				.itemsCount(u.getCart().getCartItems().stream()
				        .mapToInt(CartItem::getQuantity)
				        .sum())
				.build();
	}

	@Override
	public List<UserDTO> findAllByActiveFalse() throws Exception {
		return userR.findByActiveFalse().stream()
				.map(UserMap::buildUserDto)
				.toList();
	}

}

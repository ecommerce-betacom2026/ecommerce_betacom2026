package com.ecommerce.services.implementations;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dtos.input.CartItemReq;
import com.ecommerce.dtos.output.CartDTO;
import com.ecommerce.mappers.CartMap;
import com.ecommerce.models.Cart;
import com.ecommerce.models.CartItem;
import com.ecommerce.models.Product;
import com.ecommerce.models.User;
import com.ecommerce.repositories.ICartRepository;
import com.ecommerce.repositories.IProductRepository;
import com.ecommerce.repositories.IUserRepository;
import com.ecommerce.services.interfaces.ICartServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j 
@Service
public class CartServiceImpl implements ICartServices{

	private final ICartRepository cartR;
	private final IUserRepository userR;
	private final IProductRepository productR;
	private final CartMap cartM;
	
	@Override
	@Transactional
	public CartDTO getMyCart() throws Exception {
		log.debug("get cart from user");
		User user = getCurrentUserOrDefault();
        Cart cart = user.getCart(); 
		return cartM.buildCartDto(cart);
	}

	@Override
	@Transactional
	public CartDTO addProduct(CartItemReq request) throws Exception {
		log.debug("add product (id:{}) to cart", request.getProductID());
		if (request == null || request.getProductID() == null || request.getQuantity() == null || request.getQuantity() <= 0) {
            throw new IllegalArgumentException("Prodotto o quantità non validi");
        }
        User user = getCurrentUserOrDefault();
        Cart cart = user.getCart();
        
        Product product = productR.findById(request.getProductID())
                .orElseThrow(() -> new EntityNotFoundException("Prodotto non trovato"));

        if (product.getProductStock() != null && product.getProductStock() < request.getQuantity()) {
            throw new IllegalStateException("Quantità superiore alla disponibilità");
        }

        CartItem existingItem = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(product.getId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            int newQuantity = existingItem.getQuantity() + request.getQuantity();
            if (product.getProductStock() != null && product.getProductStock() < newQuantity) {
                throw new IllegalStateException("Quantità totale superiore alla disponibilità");
            }
            existingItem.setQuantity(newQuantity);
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(request.getQuantity());
            cart.getCartItems().add(newItem);
        }
        
        Cart savedCart = cartR.save(cart);
        return cartM.buildCartDto(savedCart);
	}

	@Override
	@Transactional
	public CartDTO updateQuantity(Integer productID, Integer quantity) throws Exception {
		if (productID == null || quantity == null) {
            throw new IllegalArgumentException("Parametri non validi");
        }
        User user = getCurrentUserOrDefault();
        Cart cart = user.getCart();

        CartItem item = cart.getCartItems().stream()
                .filter(i -> i.getProduct().getId().equals(productID))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Prodotto non presente nel carrello"));

        if (quantity <= 0) {
            cart.getCartItems().remove(item);
        } else {
            Product product = item.getProduct();
            if (product.getProductStock() != null && product.getProductStock() < quantity) {
                throw new IllegalStateException("Quantità superiore alla disponibilità");
            }
            item.setQuantity(quantity);
        }
        
        Cart savedCart = cartR.save(cart);
        return cartM.buildCartDto(savedCart);
	}

	@Override
	@Transactional
	public void removeProduct(Integer productID) throws Exception {
		if (productID == null) {
            throw new IllegalArgumentException("ID prodotto non valido");
        }
        User user = getCurrentUserOrDefault();
        Cart cart = user.getCart();

        boolean removed = cart.getCartItems().removeIf(item -> item.getProduct().getId().equals(productID));
        if (!removed) {
            throw new EntityNotFoundException("Prodotto non presente nel carrello");
        }
        
        cartR.save(cart);
	}

	@Override
	@Transactional
	public void clearCart() throws Exception {
		User user = getCurrentUserOrDefault();
        Cart cart = user.getCart();

        cart.getCartItems().clear();
        cartR.save(cart);
		
	}
	
	
	// TEST USER
	private static final Integer DEFAULT_TEST_USER_ID = 1;
	private User getCurrentUserOrDefault() {
        return userR.findById(DEFAULT_TEST_USER_ID)
                .orElseThrow(() -> new EntityNotFoundException("Utente di test non trovato")); 
    }

}

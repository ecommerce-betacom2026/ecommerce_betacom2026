package com.ecommerce.services.interfaces;

import com.ecommerce.dtos.input.CartItemReq;
import com.ecommerce.dtos.output.CartDTO;

public interface ICartServices {

    // Recupera il carrello dell'utente
    public CartDTO getMyCart(Integer userID) throws Exception;

    // Aggiunge un prodotto
    public CartDTO addProduct(CartItemReq request, Integer userID) throws Exception;

    // Modifica la quantità
    public CartDTO updateQuantity(Integer productID, Integer quantity, Integer userID) throws Exception;

    // Rimuove un prodotto
    public void removeProduct(Integer productID, Integer userID) throws Exception;

    // Svuota il carrello
    public void clearCart(Integer userID) throws Exception;
	
}

package com.ecommerce.services.interfaces;

import java.util.List;

import com.ecommerce.dtos.input.OrderReq;
import com.ecommerce.dtos.output.OrderDTO;
import com.ecommerce.enums.OrderStatus;

public interface IOrderServices {

	//Crea un ordine a partire dal carrello
	OrderDTO createOrder(OrderReq request, Integer userID) throws Exception;
	
	//Recupera gli ordini dell'utente autenticato
	List<OrderDTO> findMyOrders(Integer userID) throws Exception;   
	
	//Recupera i dettagli di un ordine
	OrderDTO findById(Integer id) throws Exception;   
	
	//Recupera tutti gli ordini (ADMIN)
	List<OrderDTO> findAll() throws Exception;   
	
	//Modifica lo stato dell'ordine (ADMIN)
	OrderDTO updateStatus(Integer id, OrderStatus status) throws Exception;    
	
	//Annulla un ordine
	void cancelOrder(Integer id) throws Exception;   

}

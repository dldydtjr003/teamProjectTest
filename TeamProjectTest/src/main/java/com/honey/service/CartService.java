package com.honey.service;

import com.honey.dto.CartDTO;

public interface CartService {

	public CartDTO get(Long id);

	public Long register(CartDTO cartDTO);

}

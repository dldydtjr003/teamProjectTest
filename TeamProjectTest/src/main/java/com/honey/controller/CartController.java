package com.honey.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.honey.service.CartService;
import com.honey.service.ItemBoardService;
import com.honey.service.MemberService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequiredArgsConstructor
@Log4j2
@RequestMapping("/honey/cart")
public class CartController {

	private final MemberService memberService;
	private final ItemBoardService itemBoardService;
	private final CartService cartService;
	
	@GetMapping("/")
	public void get(Long id) {
		
	}
}

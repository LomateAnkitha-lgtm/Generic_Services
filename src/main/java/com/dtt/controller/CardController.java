package com.dtt.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.dtt.requestDTO.ApiResponse;
import com.dtt.service.iface.CardIface;
import com.dtt.utils.AppUtil;

@RestController
@CrossOrigin(origins = "*")
public class CardController {
	
	@Autowired
	CardIface cardIface;
	static final String CLASS = "CardController";
	Logger logger = LoggerFactory.getLogger(CardController.class);

	@GetMapping("/api/get/card/by/docNum/{idDocNumber}")
	public ApiResponse getPidByIdDocNumber(@PathVariable("idDocNumber") String idDocNumber) {
		try {
			return cardIface.getPidByIdDocNumber(idDocNumber);
		} catch (Exception e) {
			logger.error("Unexpected exception", e);
			return AppUtil.createApiResponse(false, "Something went wrong", null);
		}
	}

}

package com.kartbayseven7777.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbayseven7777.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbayseven7777.domain.FavoriteStore;
import com.kartbayseven7777.dto.FavoriteStoreDTO;
import com.kartbayseven7777.dto.FavoriteStoreSearchDTO;
import com.kartbayseven7777.dto.FavoriteStorePageDTO;
import com.kartbayseven7777.service.FavoriteStoreService;
import com.kartbayseven7777.dto.common.RequestDTO;
import com.kartbayseven7777.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/favoriteStore")
@RestController
public class FavoriteStoreController {

	private final static Logger logger = LoggerFactory.getLogger(FavoriteStoreController.class);

	@Autowired
	FavoriteStoreService favoriteStoreService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<FavoriteStore> getAll() {

		List<FavoriteStore> favoriteStores = favoriteStoreService.findAll();
		
		return favoriteStores;	
	}

	@GetMapping(value = "/{favoriteStoreId}")
	@ResponseBody
	public FavoriteStoreDTO getFavoriteStore(@PathVariable Integer favoriteStoreId) {
		
		return (favoriteStoreService.getFavoriteStoreDTOById(favoriteStoreId));
	}

 	@RequestMapping(value = "/addFavoriteStore", method = RequestMethod.POST)
	public ResponseEntity<?> addFavoriteStore(@RequestBody FavoriteStoreDTO favoriteStoreDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = favoriteStoreService.addFavoriteStore(favoriteStoreDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/favoriteStores")
	public ResponseEntity<FavoriteStorePageDTO> getFavoriteStores(FavoriteStoreSearchDTO favoriteStoreSearchDTO) {
 
		return favoriteStoreService.getFavoriteStores(favoriteStoreSearchDTO);
	}	

	@RequestMapping(value = "/updateFavoriteStore", method = RequestMethod.POST)
	public ResponseEntity<?> updateFavoriteStore(@RequestBody FavoriteStoreDTO favoriteStoreDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = favoriteStoreService.updateFavoriteStore(favoriteStoreDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

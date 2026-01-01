package com.kartbayseven7777.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayseven7777.domain.FavoriteStore;
import com.kartbayseven7777.dto.FavoriteStoreDTO;
import com.kartbayseven7777.dto.FavoriteStoreSearchDTO;
import com.kartbayseven7777.dto.FavoriteStorePageDTO;
import com.kartbayseven7777.dto.FavoriteStoreConvertCriteriaDTO;
import com.kartbayseven7777.service.GenericService;
import com.kartbayseven7777.dto.common.RequestDTO;
import com.kartbayseven7777.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FavoriteStoreService extends GenericService<FavoriteStore, Integer> {

	List<FavoriteStore> findAll();

	ResultDTO addFavoriteStore(FavoriteStoreDTO favoriteStoreDTO, RequestDTO requestDTO);

	ResultDTO updateFavoriteStore(FavoriteStoreDTO favoriteStoreDTO, RequestDTO requestDTO);

    Page<FavoriteStore> getAllFavoriteStores(Pageable pageable);

    Page<FavoriteStore> getAllFavoriteStores(Specification<FavoriteStore> spec, Pageable pageable);

	ResponseEntity<FavoriteStorePageDTO> getFavoriteStores(FavoriteStoreSearchDTO favoriteStoreSearchDTO);
	
	List<FavoriteStoreDTO> convertFavoriteStoresToFavoriteStoreDTOs(List<FavoriteStore> favoriteStores, FavoriteStoreConvertCriteriaDTO convertCriteria);

	FavoriteStoreDTO getFavoriteStoreDTOById(Integer favoriteStoreId);







}






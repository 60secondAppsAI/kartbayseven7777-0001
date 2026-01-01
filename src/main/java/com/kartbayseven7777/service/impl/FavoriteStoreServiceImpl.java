package com.kartbayseven7777.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbayseven7777.dao.GenericDAO;
import com.kartbayseven7777.service.GenericService;
import com.kartbayseven7777.service.impl.GenericServiceImpl;
import com.kartbayseven7777.dao.FavoriteStoreDAO;
import com.kartbayseven7777.domain.FavoriteStore;
import com.kartbayseven7777.dto.FavoriteStoreDTO;
import com.kartbayseven7777.dto.FavoriteStoreSearchDTO;
import com.kartbayseven7777.dto.FavoriteStorePageDTO;
import com.kartbayseven7777.dto.FavoriteStoreConvertCriteriaDTO;
import com.kartbayseven7777.dto.common.RequestDTO;
import com.kartbayseven7777.dto.common.ResultDTO;
import com.kartbayseven7777.service.FavoriteStoreService;
import com.kartbayseven7777.util.ControllerUtils;





@Service
public class FavoriteStoreServiceImpl extends GenericServiceImpl<FavoriteStore, Integer> implements FavoriteStoreService {

    private final static Logger logger = LoggerFactory.getLogger(FavoriteStoreServiceImpl.class);

	@Autowired
	FavoriteStoreDAO favoriteStoreDao;

	


	@Override
	public GenericDAO<FavoriteStore, Integer> getDAO() {
		return (GenericDAO<FavoriteStore, Integer>) favoriteStoreDao;
	}
	
	public List<FavoriteStore> findAll () {
		List<FavoriteStore> favoriteStores = favoriteStoreDao.findAll();
		
		return favoriteStores;	
		
	}

	public ResultDTO addFavoriteStore(FavoriteStoreDTO favoriteStoreDTO, RequestDTO requestDTO) {

		FavoriteStore favoriteStore = new FavoriteStore();

		favoriteStore.setFavoriteStoreId(favoriteStoreDTO.getFavoriteStoreId());


		favoriteStore.setStoreName(favoriteStoreDTO.getStoreName());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		favoriteStore = favoriteStoreDao.save(favoriteStore);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<FavoriteStore> getAllFavoriteStores(Pageable pageable) {
		return favoriteStoreDao.findAll(pageable);
	}

	public Page<FavoriteStore> getAllFavoriteStores(Specification<FavoriteStore> spec, Pageable pageable) {
		return favoriteStoreDao.findAll(spec, pageable);
	}

	public ResponseEntity<FavoriteStorePageDTO> getFavoriteStores(FavoriteStoreSearchDTO favoriteStoreSearchDTO) {
	
			Integer favoriteStoreId = favoriteStoreSearchDTO.getFavoriteStoreId(); 
 			String storeName = favoriteStoreSearchDTO.getStoreName(); 
 			String sortBy = favoriteStoreSearchDTO.getSortBy();
			String sortOrder = favoriteStoreSearchDTO.getSortOrder();
			String searchQuery = favoriteStoreSearchDTO.getSearchQuery();
			Integer page = favoriteStoreSearchDTO.getPage();
			Integer size = favoriteStoreSearchDTO.getSize();

	        Specification<FavoriteStore> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, favoriteStoreId, "favoriteStoreId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, storeName, "storeName"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("storeName")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<FavoriteStore> favoriteStores = this.getAllFavoriteStores(spec, pageable);
		
		//System.out.println(String.valueOf(favoriteStores.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(favoriteStores.getTotalPages()));
		
		List<FavoriteStore> favoriteStoresList = favoriteStores.getContent();
		
		FavoriteStoreConvertCriteriaDTO convertCriteria = new FavoriteStoreConvertCriteriaDTO();
		List<FavoriteStoreDTO> favoriteStoreDTOs = this.convertFavoriteStoresToFavoriteStoreDTOs(favoriteStoresList,convertCriteria);
		
		FavoriteStorePageDTO favoriteStorePageDTO = new FavoriteStorePageDTO();
		favoriteStorePageDTO.setFavoriteStores(favoriteStoreDTOs);
		favoriteStorePageDTO.setTotalElements(favoriteStores.getTotalElements());
		return ResponseEntity.ok(favoriteStorePageDTO);
	}

	public List<FavoriteStoreDTO> convertFavoriteStoresToFavoriteStoreDTOs(List<FavoriteStore> favoriteStores, FavoriteStoreConvertCriteriaDTO convertCriteria) {
		
		List<FavoriteStoreDTO> favoriteStoreDTOs = new ArrayList<FavoriteStoreDTO>();
		
		for (FavoriteStore favoriteStore : favoriteStores) {
			favoriteStoreDTOs.add(convertFavoriteStoreToFavoriteStoreDTO(favoriteStore,convertCriteria));
		}
		
		return favoriteStoreDTOs;

	}
	
	public FavoriteStoreDTO convertFavoriteStoreToFavoriteStoreDTO(FavoriteStore favoriteStore, FavoriteStoreConvertCriteriaDTO convertCriteria) {
		
		FavoriteStoreDTO favoriteStoreDTO = new FavoriteStoreDTO();
		
		favoriteStoreDTO.setFavoriteStoreId(favoriteStore.getFavoriteStoreId());

	
		favoriteStoreDTO.setStoreName(favoriteStore.getStoreName());

	

		
		return favoriteStoreDTO;
	}

	public ResultDTO updateFavoriteStore(FavoriteStoreDTO favoriteStoreDTO, RequestDTO requestDTO) {
		
		FavoriteStore favoriteStore = favoriteStoreDao.getById(favoriteStoreDTO.getFavoriteStoreId());

		favoriteStore.setFavoriteStoreId(ControllerUtils.setValue(favoriteStore.getFavoriteStoreId(), favoriteStoreDTO.getFavoriteStoreId()));

		favoriteStore.setStoreName(ControllerUtils.setValue(favoriteStore.getStoreName(), favoriteStoreDTO.getStoreName()));



        favoriteStore = favoriteStoreDao.save(favoriteStore);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FavoriteStoreDTO getFavoriteStoreDTOById(Integer favoriteStoreId) {
	
		FavoriteStore favoriteStore = favoriteStoreDao.getById(favoriteStoreId);
			
		
		FavoriteStoreConvertCriteriaDTO convertCriteria = new FavoriteStoreConvertCriteriaDTO();
		return(this.convertFavoriteStoreToFavoriteStoreDTO(favoriteStore,convertCriteria));
	}







}

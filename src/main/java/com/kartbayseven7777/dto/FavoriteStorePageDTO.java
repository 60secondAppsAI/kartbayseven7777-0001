package com.kartbayseven7777.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class FavoriteStorePageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<FavoriteStoreDTO> favoriteStores;
}






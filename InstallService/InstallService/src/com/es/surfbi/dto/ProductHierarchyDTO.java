package com.es.surfbi.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class ProductHierarchyDTO implements Serializable {

	private static final long serialVersionUID = -2533738492963217256L;
	
	private Set<String> platforms = new TreeSet<String>();
	private Set<String> productTypes = new TreeSet<String>();
	private Map<String, String> productItemTitlesMap = new HashMap<String, String>();
	private List<ProductDTO> items = new ArrayList<ProductDTO>();
	
	private Set<String> models = new TreeSet<String>();
	private Set<String> displayFeatures = new TreeSet<String>();
	private Map<String, String> interactiveItemTitlesMap = new HashMap<String, String>();
	private List<InteractiveDTO> interactives = new ArrayList<InteractiveDTO>();
	
	private Set<String> displayAreas = new TreeSet<String>();	
	private Map<String, String> promoItemTitlesMap = new HashMap<String, String>();
	private List<PromoDTO> promos = new ArrayList<PromoDTO>();
	
	public ProductHierarchyDTO() {
	
	}

	public Set<String> getPlatforms() {
		return platforms;
	}

	public void setPlatforms(Set<String> platforms) {
		this.platforms = platforms;
	}
	
	public void setPlatform(String platform) {
		this.platforms.add(platform);
	}

	public Set<String> getProductTypes() {
		return productTypes;
	}

	public void setProductTypes(Set<String> productTypes) {
		this.productTypes = productTypes;
	}
	
	public void setProductType(String productType) {
		this.productTypes.add(productType);
	}

	public Map<String, String> getProductItemTitlesMap() {
		return productItemTitlesMap;
	}

	public void setProductItemTitlesMap(Map<String, String> productItemTitlesMap) {
		this.productItemTitlesMap = productItemTitlesMap;
	}

	public void setProductItemTitle(String productItem, String productTitle) {
		this.productItemTitlesMap.put(productItem, productTitle);		
	}
	
	public List<ProductDTO> getItems() {
		return items;
	}

	public void setItems(List<ProductDTO> items) {
		this.items = items;
	}
	
	public void setItem(ProductDTO item) {
		this.items.add(item);
	}

	public List<InteractiveDTO> getInteractives() {
		return interactives;
	}

	public Set<String> getModels() {
		return models;
	}

	public void setModels(Set<String> models) {
		this.models = models;
	}
	
	public void setModel(String model) {
		this.models.add(model);
	}

	public Set<String> getDisplayFeatures() {
		return displayFeatures;
	}

	public void setDisplayFeatures(Set<String> displayFeatures) {
		this.displayFeatures = displayFeatures;
	}

	public void setDisplayFeature(String displayFeature) {
		this.displayFeatures.add(displayFeature);
	}
	
	public Map<String, String> getInteractiveItemTitlesMap() {
		return interactiveItemTitlesMap;
	}

	public void setInteractiveItemTitlesMap(Map<String, String> interactiveItemTitlesMap) {
		this.interactiveItemTitlesMap = interactiveItemTitlesMap;
	}

	public void setInteractiveItemTitle(String interactiveItem, String interactiveTitle) {
		this.interactiveItemTitlesMap.put(interactiveItem, interactiveTitle);		
	}
	
	public void setInteractives(List<InteractiveDTO> interactives) {
		this.interactives = interactives;
	}
	
	public void setInteractive(InteractiveDTO interactive) {
		this.interactives.add(interactive);
	}

	public Set<String> getDisplayAreas() {
		return displayAreas;
	}

	public void setDisplayAreas(Set<String> displayAreas) {
		this.displayAreas = displayAreas;
	}

	public void setDisplayArea(String displayArea) {
		this.displayAreas.add(displayArea);
	}
	
	public Map<String, String> getPromoItemTitlesMap() {
		return promoItemTitlesMap;
	}

	public void setPromoItemTitlesMap(Map<String, String> promoItemTitlesMap) {
		this.promoItemTitlesMap = promoItemTitlesMap;
	}
	
	public void setPromoItemTitle(String promoItem, String promoTitle) {
		this.promoItemTitlesMap.put(promoItem, promoTitle);
	}

	public List<PromoDTO> getPromos() {
		return promos;
	}

	public void setPromos(List<PromoDTO> promos) {
		this.promos = promos;
	}
	
	public void setPromo(PromoDTO promo) {
		this.promos.add(promo);
	}
}

package com.jccedano.shipping.data.model;

public class CarrierDto {
    private int id;
    private String name;
    private String country_code;
    private String track_url;
    private String logo;
    private Double box_weight_limit;
    private Double pallet_weight_limit;


    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCountryCode() { return country_code; }
    public String getTrackUrl() { return track_url; }
    public String getLogo() { return logo; }
    public Double getBoxWeightLimit() { return box_weight_limit; }
    public Double getPalletWeightLimit() { return pallet_weight_limit; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCountryCode(String countryCode) { this.country_code = countryCode; }
    public void setTrackUrl(String trackUrl) { this.track_url = trackUrl; }
    public void setLogo(String logo) { this.logo = logo; }
    public void setBoxWeightLimit(Double boxWeightLimit) { this.box_weight_limit = boxWeightLimit; }
    public void setPalletWeightLimit(Double palletWeightLimit) { this.pallet_weight_limit = palletWeightLimit; }
}

package com.jccedano.shipping.data.api;

import com.jccedano.shipping.data.model.CatalogProductDto;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface CatalogProductApi {
    @POST("catalog-products")
    @Headers("Content-Type: application/json")
    Call<CatalogProductDto> createCatalogProduct(@Body CatalogProductDto catalogProductDto);

    @GET("catalog-products/products")
    @Headers("Content-Type: application/json")
    Call<List<CatalogProductDto>> getAllCatalogProducts();

}

package com.jccedano.shipping.data.api;

import com.jccedano.shipping.data.model.ProductDto;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface ProductApi {
    @POST("products")
    @Headers("Content-Type: application/json")
    Call<ProductDto> createProduct(@Body ProductDto productDto);
}
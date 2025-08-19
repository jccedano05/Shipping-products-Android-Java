package com.jccedano.shipping.data.api;

import com.jccedano.shipping.data.model.CarrierDto;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;

public interface CarrierApi {

    @GET("https://api-test.envia.com/available-carrier/{country_code}/{international}")
    Call<ListResponse<CarrierDto>> getCarriers(
            @Header("Authorization") String token,
            @Path("country_code") String countryCode,
            @Path("international") int international
    );

    class ListResponse<T> {
        private List<T> data;
        public List<T> getData() { return data; }
    }
}

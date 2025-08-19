package com.jccedano.shipping.data.api;

import com.jccedano.shipping.data.model.CountryDto;
import com.jccedano.shipping.data.model.StateDto;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface LocationApi {

    // URL completa para países
    @GET("https://queries.envia.com/country")
    Call<ListResponse<CountryDto>> getCountries();

    // URL completa para estados
    @GET("https://queries.envia.com/state")
    Call<ListResponse<StateDto>> getStates(@Query("country_code") String countryCode);

    class ListResponse<T> {
        private List<T> data;
        public List<T> getData() { return data; }
    }
}

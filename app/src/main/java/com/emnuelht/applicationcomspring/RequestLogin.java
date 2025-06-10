package com.emnuelht.applicationcomspring;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.POST;

public interface RequestLogin {
    @POST("login.api")
    Call<List<LoginResponse>> getResponse();
}

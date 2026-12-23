package com.eddyizm.tempus.github.api.release;

import com.eddyizm.tempus.github.models.LatestRelease;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ReleaseService {
    @GET("repos/{owner}/{repo}/releases?per_page=5")
    Call<List<LatestRelease>> getReleases(@Path("owner") String owner, @Path("repo") String repo);
}

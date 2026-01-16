package com.tajwidmonitor.data.repository;

import com.tajwidmonitor.data.api.TajwidApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class HalaqohRepository_Factory implements Factory<HalaqohRepository> {
  private final Provider<TajwidApiService> apiServiceProvider;

  public HalaqohRepository_Factory(Provider<TajwidApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public HalaqohRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static HalaqohRepository_Factory create(Provider<TajwidApiService> apiServiceProvider) {
    return new HalaqohRepository_Factory(apiServiceProvider);
  }

  public static HalaqohRepository newInstance(TajwidApiService apiService) {
    return new HalaqohRepository(apiService);
  }
}

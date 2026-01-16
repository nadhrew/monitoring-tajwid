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
public final class DashboardRepository_Factory implements Factory<DashboardRepository> {
  private final Provider<TajwidApiService> apiServiceProvider;

  public DashboardRepository_Factory(Provider<TajwidApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public DashboardRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static DashboardRepository_Factory create(Provider<TajwidApiService> apiServiceProvider) {
    return new DashboardRepository_Factory(apiServiceProvider);
  }

  public static DashboardRepository newInstance(TajwidApiService apiService) {
    return new DashboardRepository(apiService);
  }
}

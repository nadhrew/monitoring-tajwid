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
public final class SubmissionRepository_Factory implements Factory<SubmissionRepository> {
  private final Provider<TajwidApiService> apiServiceProvider;

  public SubmissionRepository_Factory(Provider<TajwidApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public SubmissionRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static SubmissionRepository_Factory create(Provider<TajwidApiService> apiServiceProvider) {
    return new SubmissionRepository_Factory(apiServiceProvider);
  }

  public static SubmissionRepository newInstance(TajwidApiService apiService) {
    return new SubmissionRepository(apiService);
  }
}

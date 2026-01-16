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
public final class TaskRepository_Factory implements Factory<TaskRepository> {
  private final Provider<TajwidApiService> apiServiceProvider;

  public TaskRepository_Factory(Provider<TajwidApiService> apiServiceProvider) {
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public TaskRepository get() {
    return newInstance(apiServiceProvider.get());
  }

  public static TaskRepository_Factory create(Provider<TajwidApiService> apiServiceProvider) {
    return new TaskRepository_Factory(apiServiceProvider);
  }

  public static TaskRepository newInstance(TajwidApiService apiService) {
    return new TaskRepository(apiService);
  }
}

package com.tajwidmonitor.ui.santri;

import com.tajwidmonitor.data.repository.AuthRepository;
import com.tajwidmonitor.data.repository.HalaqohRepository;
import com.tajwidmonitor.data.repository.TaskRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class HomeSantriViewModel_Factory implements Factory<HomeSantriViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<HalaqohRepository> halaqohRepositoryProvider;

  private final Provider<TaskRepository> taskRepositoryProvider;

  public HomeSantriViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<HalaqohRepository> halaqohRepositoryProvider,
      Provider<TaskRepository> taskRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.halaqohRepositoryProvider = halaqohRepositoryProvider;
    this.taskRepositoryProvider = taskRepositoryProvider;
  }

  @Override
  public HomeSantriViewModel get() {
    return newInstance(authRepositoryProvider.get(), halaqohRepositoryProvider.get(), taskRepositoryProvider.get());
  }

  public static HomeSantriViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<HalaqohRepository> halaqohRepositoryProvider,
      Provider<TaskRepository> taskRepositoryProvider) {
    return new HomeSantriViewModel_Factory(authRepositoryProvider, halaqohRepositoryProvider, taskRepositoryProvider);
  }

  public static HomeSantriViewModel newInstance(AuthRepository authRepository,
      HalaqohRepository halaqohRepository, TaskRepository taskRepository) {
    return new HomeSantriViewModel(authRepository, halaqohRepository, taskRepository);
  }
}

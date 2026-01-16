package com.tajwidmonitor.ui.guru;

import com.tajwidmonitor.data.repository.AuthRepository;
import com.tajwidmonitor.data.repository.DashboardRepository;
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
public final class HomeGuruViewModel_Factory implements Factory<HomeGuruViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<DashboardRepository> dashboardRepositoryProvider;

  public HomeGuruViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<DashboardRepository> dashboardRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.dashboardRepositoryProvider = dashboardRepositoryProvider;
  }

  @Override
  public HomeGuruViewModel get() {
    return newInstance(authRepositoryProvider.get(), dashboardRepositoryProvider.get());
  }

  public static HomeGuruViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<DashboardRepository> dashboardRepositoryProvider) {
    return new HomeGuruViewModel_Factory(authRepositoryProvider, dashboardRepositoryProvider);
  }

  public static HomeGuruViewModel newInstance(AuthRepository authRepository,
      DashboardRepository dashboardRepository) {
    return new HomeGuruViewModel(authRepository, dashboardRepository);
  }
}

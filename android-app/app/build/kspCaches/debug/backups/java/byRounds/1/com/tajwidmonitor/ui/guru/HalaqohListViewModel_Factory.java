package com.tajwidmonitor.ui.guru;

import com.tajwidmonitor.data.repository.HalaqohRepository;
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
public final class HalaqohListViewModel_Factory implements Factory<HalaqohListViewModel> {
  private final Provider<HalaqohRepository> halaqohRepositoryProvider;

  public HalaqohListViewModel_Factory(Provider<HalaqohRepository> halaqohRepositoryProvider) {
    this.halaqohRepositoryProvider = halaqohRepositoryProvider;
  }

  @Override
  public HalaqohListViewModel get() {
    return newInstance(halaqohRepositoryProvider.get());
  }

  public static HalaqohListViewModel_Factory create(
      Provider<HalaqohRepository> halaqohRepositoryProvider) {
    return new HalaqohListViewModel_Factory(halaqohRepositoryProvider);
  }

  public static HalaqohListViewModel newInstance(HalaqohRepository halaqohRepository) {
    return new HalaqohListViewModel(halaqohRepository);
  }
}

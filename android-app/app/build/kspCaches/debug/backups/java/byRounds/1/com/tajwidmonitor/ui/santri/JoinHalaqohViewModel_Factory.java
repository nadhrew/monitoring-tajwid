package com.tajwidmonitor.ui.santri;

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
public final class JoinHalaqohViewModel_Factory implements Factory<JoinHalaqohViewModel> {
  private final Provider<HalaqohRepository> halaqohRepositoryProvider;

  public JoinHalaqohViewModel_Factory(Provider<HalaqohRepository> halaqohRepositoryProvider) {
    this.halaqohRepositoryProvider = halaqohRepositoryProvider;
  }

  @Override
  public JoinHalaqohViewModel get() {
    return newInstance(halaqohRepositoryProvider.get());
  }

  public static JoinHalaqohViewModel_Factory create(
      Provider<HalaqohRepository> halaqohRepositoryProvider) {
    return new JoinHalaqohViewModel_Factory(halaqohRepositoryProvider);
  }

  public static JoinHalaqohViewModel newInstance(HalaqohRepository halaqohRepository) {
    return new JoinHalaqohViewModel(halaqohRepository);
  }
}

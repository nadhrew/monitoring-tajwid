package com.tajwidmonitor.ui.shared;

import com.tajwidmonitor.data.repository.MaterialRepository;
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
public final class TajwidMaterialsViewModel_Factory implements Factory<TajwidMaterialsViewModel> {
  private final Provider<MaterialRepository> materialRepositoryProvider;

  public TajwidMaterialsViewModel_Factory(Provider<MaterialRepository> materialRepositoryProvider) {
    this.materialRepositoryProvider = materialRepositoryProvider;
  }

  @Override
  public TajwidMaterialsViewModel get() {
    return newInstance(materialRepositoryProvider.get());
  }

  public static TajwidMaterialsViewModel_Factory create(
      Provider<MaterialRepository> materialRepositoryProvider) {
    return new TajwidMaterialsViewModel_Factory(materialRepositoryProvider);
  }

  public static TajwidMaterialsViewModel newInstance(MaterialRepository materialRepository) {
    return new TajwidMaterialsViewModel(materialRepository);
  }
}

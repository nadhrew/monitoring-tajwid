package com.tajwidmonitor.ui.santri;

import androidx.lifecycle.SavedStateHandle;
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
public final class HalaqohDetailSantriViewModel_Factory implements Factory<HalaqohDetailSantriViewModel> {
  private final Provider<HalaqohRepository> halaqohRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public HalaqohDetailSantriViewModel_Factory(Provider<HalaqohRepository> halaqohRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.halaqohRepositoryProvider = halaqohRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public HalaqohDetailSantriViewModel get() {
    return newInstance(halaqohRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static HalaqohDetailSantriViewModel_Factory create(
      Provider<HalaqohRepository> halaqohRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new HalaqohDetailSantriViewModel_Factory(halaqohRepositoryProvider, savedStateHandleProvider);
  }

  public static HalaqohDetailSantriViewModel newInstance(HalaqohRepository halaqohRepository,
      SavedStateHandle savedStateHandle) {
    return new HalaqohDetailSantriViewModel(halaqohRepository, savedStateHandle);
  }
}

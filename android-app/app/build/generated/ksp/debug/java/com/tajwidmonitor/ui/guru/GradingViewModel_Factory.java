package com.tajwidmonitor.ui.guru;

import com.tajwidmonitor.data.repository.SubmissionRepository;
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
public final class GradingViewModel_Factory implements Factory<GradingViewModel> {
  private final Provider<SubmissionRepository> submissionRepositoryProvider;

  public GradingViewModel_Factory(Provider<SubmissionRepository> submissionRepositoryProvider) {
    this.submissionRepositoryProvider = submissionRepositoryProvider;
  }

  @Override
  public GradingViewModel get() {
    return newInstance(submissionRepositoryProvider.get());
  }

  public static GradingViewModel_Factory create(
      Provider<SubmissionRepository> submissionRepositoryProvider) {
    return new GradingViewModel_Factory(submissionRepositoryProvider);
  }

  public static GradingViewModel newInstance(SubmissionRepository submissionRepository) {
    return new GradingViewModel(submissionRepository);
  }
}

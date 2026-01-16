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
public final class SubmissionsViewModel_Factory implements Factory<SubmissionsViewModel> {
  private final Provider<SubmissionRepository> submissionRepositoryProvider;

  public SubmissionsViewModel_Factory(Provider<SubmissionRepository> submissionRepositoryProvider) {
    this.submissionRepositoryProvider = submissionRepositoryProvider;
  }

  @Override
  public SubmissionsViewModel get() {
    return newInstance(submissionRepositoryProvider.get());
  }

  public static SubmissionsViewModel_Factory create(
      Provider<SubmissionRepository> submissionRepositoryProvider) {
    return new SubmissionsViewModel_Factory(submissionRepositoryProvider);
  }

  public static SubmissionsViewModel newInstance(SubmissionRepository submissionRepository) {
    return new SubmissionsViewModel(submissionRepository);
  }
}

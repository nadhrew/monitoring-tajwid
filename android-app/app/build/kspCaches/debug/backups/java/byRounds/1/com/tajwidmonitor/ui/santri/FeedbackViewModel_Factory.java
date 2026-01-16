package com.tajwidmonitor.ui.santri;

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
public final class FeedbackViewModel_Factory implements Factory<FeedbackViewModel> {
  private final Provider<SubmissionRepository> submissionRepositoryProvider;

  public FeedbackViewModel_Factory(Provider<SubmissionRepository> submissionRepositoryProvider) {
    this.submissionRepositoryProvider = submissionRepositoryProvider;
  }

  @Override
  public FeedbackViewModel get() {
    return newInstance(submissionRepositoryProvider.get());
  }

  public static FeedbackViewModel_Factory create(
      Provider<SubmissionRepository> submissionRepositoryProvider) {
    return new FeedbackViewModel_Factory(submissionRepositoryProvider);
  }

  public static FeedbackViewModel newInstance(SubmissionRepository submissionRepository) {
    return new FeedbackViewModel(submissionRepository);
  }
}

package com.tajwidmonitor.ui.guru;

import androidx.lifecycle.SavedStateHandle;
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
public final class CreateTaskViewModel_Factory implements Factory<CreateTaskViewModel> {
  private final Provider<TaskRepository> taskRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public CreateTaskViewModel_Factory(Provider<TaskRepository> taskRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.taskRepositoryProvider = taskRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public CreateTaskViewModel get() {
    return newInstance(taskRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static CreateTaskViewModel_Factory create(Provider<TaskRepository> taskRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new CreateTaskViewModel_Factory(taskRepositoryProvider, savedStateHandleProvider);
  }

  public static CreateTaskViewModel newInstance(TaskRepository taskRepository,
      SavedStateHandle savedStateHandle) {
    return new CreateTaskViewModel(taskRepository, savedStateHandle);
  }
}

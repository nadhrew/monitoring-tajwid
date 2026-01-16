package com.tajwidmonitor.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.tajwidmonitor.data.repository.AuthRepository;
import dagger.internal.DaggerGenerated;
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
public final class StatusCheckWorker_Factory {
  private final Provider<AuthRepository> authRepositoryProvider;

  public StatusCheckWorker_Factory(Provider<AuthRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  public StatusCheckWorker get(Context appContext, WorkerParameters workerParams) {
    return newInstance(appContext, workerParams, authRepositoryProvider.get());
  }

  public static StatusCheckWorker_Factory create(Provider<AuthRepository> authRepositoryProvider) {
    return new StatusCheckWorker_Factory(authRepositoryProvider);
  }

  public static StatusCheckWorker newInstance(Context appContext, WorkerParameters workerParams,
      AuthRepository authRepository) {
    return new StatusCheckWorker(appContext, workerParams, authRepository);
  }
}

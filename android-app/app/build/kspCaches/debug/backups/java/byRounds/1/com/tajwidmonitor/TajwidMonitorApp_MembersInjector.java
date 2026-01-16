package com.tajwidmonitor;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class TajwidMonitorApp_MembersInjector implements MembersInjector<TajwidMonitorApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public TajwidMonitorApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<TajwidMonitorApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new TajwidMonitorApp_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(TajwidMonitorApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.tajwidmonitor.TajwidMonitorApp.workerFactory")
  public static void injectWorkerFactory(TajwidMonitorApp instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}

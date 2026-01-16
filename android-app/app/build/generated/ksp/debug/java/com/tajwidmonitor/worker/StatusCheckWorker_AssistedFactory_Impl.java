package com.tajwidmonitor.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class StatusCheckWorker_AssistedFactory_Impl implements StatusCheckWorker_AssistedFactory {
  private final StatusCheckWorker_Factory delegateFactory;

  StatusCheckWorker_AssistedFactory_Impl(StatusCheckWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public StatusCheckWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<StatusCheckWorker_AssistedFactory> create(
      StatusCheckWorker_Factory delegateFactory) {
    return InstanceFactory.create(new StatusCheckWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<StatusCheckWorker_AssistedFactory> createFactoryProvider(
      StatusCheckWorker_Factory delegateFactory) {
    return InstanceFactory.create(new StatusCheckWorker_AssistedFactory_Impl(delegateFactory));
  }
}

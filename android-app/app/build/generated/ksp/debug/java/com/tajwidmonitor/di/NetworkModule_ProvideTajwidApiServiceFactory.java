package com.tajwidmonitor.di;

import com.tajwidmonitor.data.api.TajwidApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NetworkModule_ProvideTajwidApiServiceFactory implements Factory<TajwidApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideTajwidApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public TajwidApiService get() {
    return provideTajwidApiService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideTajwidApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideTajwidApiServiceFactory(retrofitProvider);
  }

  public static TajwidApiService provideTajwidApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideTajwidApiService(retrofit));
  }
}

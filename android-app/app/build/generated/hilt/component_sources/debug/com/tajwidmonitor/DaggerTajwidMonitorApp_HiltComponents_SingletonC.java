package com.tajwidmonitor;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.squareup.moshi.Moshi;
import com.tajwidmonitor.data.api.AuthInterceptor;
import com.tajwidmonitor.data.api.TajwidApiService;
import com.tajwidmonitor.data.local.TokenManager;
import com.tajwidmonitor.data.repository.AuthRepository;
import com.tajwidmonitor.data.repository.ChatRepository;
import com.tajwidmonitor.data.repository.DashboardRepository;
import com.tajwidmonitor.data.repository.HalaqohRepository;
import com.tajwidmonitor.data.repository.MaterialRepository;
import com.tajwidmonitor.data.repository.SubmissionRepository;
import com.tajwidmonitor.data.repository.TaskRepository;
import com.tajwidmonitor.di.NetworkModule_ProvideAuthInterceptorFactory;
import com.tajwidmonitor.di.NetworkModule_ProvideMoshiFactory;
import com.tajwidmonitor.di.NetworkModule_ProvideOkHttpClientFactory;
import com.tajwidmonitor.di.NetworkModule_ProvideRetrofitFactory;
import com.tajwidmonitor.di.NetworkModule_ProvideTajwidApiServiceFactory;
import com.tajwidmonitor.di.NetworkModule_ProvideTokenManagerFactory;
import com.tajwidmonitor.ui.auth.AuthViewModel;
import com.tajwidmonitor.ui.auth.AuthViewModel_HiltModules;
import com.tajwidmonitor.ui.chat.ChatViewModel;
import com.tajwidmonitor.ui.chat.ChatViewModel_HiltModules;
import com.tajwidmonitor.ui.guru.CreateTaskViewModel;
import com.tajwidmonitor.ui.guru.CreateTaskViewModel_HiltModules;
import com.tajwidmonitor.ui.guru.GradingViewModel;
import com.tajwidmonitor.ui.guru.GradingViewModel_HiltModules;
import com.tajwidmonitor.ui.guru.HalaqohListViewModel;
import com.tajwidmonitor.ui.guru.HalaqohListViewModel_HiltModules;
import com.tajwidmonitor.ui.guru.HalaqohViewModel;
import com.tajwidmonitor.ui.guru.HalaqohViewModel_HiltModules;
import com.tajwidmonitor.ui.guru.HomeGuruViewModel;
import com.tajwidmonitor.ui.guru.HomeGuruViewModel_HiltModules;
import com.tajwidmonitor.ui.guru.SubmissionsViewModel;
import com.tajwidmonitor.ui.guru.SubmissionsViewModel_HiltModules;
import com.tajwidmonitor.ui.santri.FeedbackViewModel;
import com.tajwidmonitor.ui.santri.FeedbackViewModel_HiltModules;
import com.tajwidmonitor.ui.santri.HalaqohDetailSantriViewModel;
import com.tajwidmonitor.ui.santri.HalaqohDetailSantriViewModel_HiltModules;
import com.tajwidmonitor.ui.santri.HomeSantriViewModel;
import com.tajwidmonitor.ui.santri.HomeSantriViewModel_HiltModules;
import com.tajwidmonitor.ui.santri.JoinHalaqohViewModel;
import com.tajwidmonitor.ui.santri.JoinHalaqohViewModel_HiltModules;
import com.tajwidmonitor.ui.santri.ProfileViewModel;
import com.tajwidmonitor.ui.santri.ProfileViewModel_HiltModules;
import com.tajwidmonitor.ui.santri.TaskViewModel;
import com.tajwidmonitor.ui.santri.TaskViewModel_HiltModules;
import com.tajwidmonitor.ui.shared.TajwidMaterialsViewModel;
import com.tajwidmonitor.ui.shared.TajwidMaterialsViewModel_HiltModules;
import com.tajwidmonitor.worker.StatusCheckWorker;
import com.tajwidmonitor.worker.StatusCheckWorker_AssistedFactory;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerTajwidMonitorApp_HiltComponents_SingletonC {
  private DaggerTajwidMonitorApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public TajwidMonitorApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements TajwidMonitorApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public TajwidMonitorApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements TajwidMonitorApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public TajwidMonitorApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements TajwidMonitorApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public TajwidMonitorApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements TajwidMonitorApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public TajwidMonitorApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements TajwidMonitorApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public TajwidMonitorApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements TajwidMonitorApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public TajwidMonitorApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements TajwidMonitorApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public TajwidMonitorApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends TajwidMonitorApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends TajwidMonitorApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends TajwidMonitorApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends TajwidMonitorApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(15).put(LazyClassKeyProvider.com_tajwidmonitor_ui_auth_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_chat_ChatViewModel, ChatViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_CreateTaskViewModel, CreateTaskViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_FeedbackViewModel, FeedbackViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_GradingViewModel, GradingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_HalaqohDetailSantriViewModel, HalaqohDetailSantriViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_HalaqohListViewModel, HalaqohListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_HalaqohViewModel, HalaqohViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_HomeGuruViewModel, HomeGuruViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_HomeSantriViewModel, HomeSantriViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_JoinHalaqohViewModel, JoinHalaqohViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_SubmissionsViewModel, SubmissionsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_shared_TajwidMaterialsViewModel, TajwidMaterialsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_TaskViewModel, TaskViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_tajwidmonitor_ui_santri_TaskViewModel = "com.tajwidmonitor.ui.santri.TaskViewModel";

      static String com_tajwidmonitor_ui_shared_TajwidMaterialsViewModel = "com.tajwidmonitor.ui.shared.TajwidMaterialsViewModel";

      static String com_tajwidmonitor_ui_santri_JoinHalaqohViewModel = "com.tajwidmonitor.ui.santri.JoinHalaqohViewModel";

      static String com_tajwidmonitor_ui_guru_GradingViewModel = "com.tajwidmonitor.ui.guru.GradingViewModel";

      static String com_tajwidmonitor_ui_chat_ChatViewModel = "com.tajwidmonitor.ui.chat.ChatViewModel";

      static String com_tajwidmonitor_ui_guru_HalaqohListViewModel = "com.tajwidmonitor.ui.guru.HalaqohListViewModel";

      static String com_tajwidmonitor_ui_santri_ProfileViewModel = "com.tajwidmonitor.ui.santri.ProfileViewModel";

      static String com_tajwidmonitor_ui_guru_HalaqohViewModel = "com.tajwidmonitor.ui.guru.HalaqohViewModel";

      static String com_tajwidmonitor_ui_auth_AuthViewModel = "com.tajwidmonitor.ui.auth.AuthViewModel";

      static String com_tajwidmonitor_ui_santri_FeedbackViewModel = "com.tajwidmonitor.ui.santri.FeedbackViewModel";

      static String com_tajwidmonitor_ui_guru_HomeGuruViewModel = "com.tajwidmonitor.ui.guru.HomeGuruViewModel";

      static String com_tajwidmonitor_ui_santri_HomeSantriViewModel = "com.tajwidmonitor.ui.santri.HomeSantriViewModel";

      static String com_tajwidmonitor_ui_santri_HalaqohDetailSantriViewModel = "com.tajwidmonitor.ui.santri.HalaqohDetailSantriViewModel";

      static String com_tajwidmonitor_ui_guru_SubmissionsViewModel = "com.tajwidmonitor.ui.guru.SubmissionsViewModel";

      static String com_tajwidmonitor_ui_guru_CreateTaskViewModel = "com.tajwidmonitor.ui.guru.CreateTaskViewModel";

      @KeepFieldType
      TaskViewModel com_tajwidmonitor_ui_santri_TaskViewModel2;

      @KeepFieldType
      TajwidMaterialsViewModel com_tajwidmonitor_ui_shared_TajwidMaterialsViewModel2;

      @KeepFieldType
      JoinHalaqohViewModel com_tajwidmonitor_ui_santri_JoinHalaqohViewModel2;

      @KeepFieldType
      GradingViewModel com_tajwidmonitor_ui_guru_GradingViewModel2;

      @KeepFieldType
      ChatViewModel com_tajwidmonitor_ui_chat_ChatViewModel2;

      @KeepFieldType
      HalaqohListViewModel com_tajwidmonitor_ui_guru_HalaqohListViewModel2;

      @KeepFieldType
      ProfileViewModel com_tajwidmonitor_ui_santri_ProfileViewModel2;

      @KeepFieldType
      HalaqohViewModel com_tajwidmonitor_ui_guru_HalaqohViewModel2;

      @KeepFieldType
      AuthViewModel com_tajwidmonitor_ui_auth_AuthViewModel2;

      @KeepFieldType
      FeedbackViewModel com_tajwidmonitor_ui_santri_FeedbackViewModel2;

      @KeepFieldType
      HomeGuruViewModel com_tajwidmonitor_ui_guru_HomeGuruViewModel2;

      @KeepFieldType
      HomeSantriViewModel com_tajwidmonitor_ui_santri_HomeSantriViewModel2;

      @KeepFieldType
      HalaqohDetailSantriViewModel com_tajwidmonitor_ui_santri_HalaqohDetailSantriViewModel2;

      @KeepFieldType
      SubmissionsViewModel com_tajwidmonitor_ui_guru_SubmissionsViewModel2;

      @KeepFieldType
      CreateTaskViewModel com_tajwidmonitor_ui_guru_CreateTaskViewModel2;
    }
  }

  private static final class ViewModelCImpl extends TajwidMonitorApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<ChatViewModel> chatViewModelProvider;

    private Provider<CreateTaskViewModel> createTaskViewModelProvider;

    private Provider<FeedbackViewModel> feedbackViewModelProvider;

    private Provider<GradingViewModel> gradingViewModelProvider;

    private Provider<HalaqohDetailSantriViewModel> halaqohDetailSantriViewModelProvider;

    private Provider<HalaqohListViewModel> halaqohListViewModelProvider;

    private Provider<HalaqohViewModel> halaqohViewModelProvider;

    private Provider<HomeGuruViewModel> homeGuruViewModelProvider;

    private Provider<HomeSantriViewModel> homeSantriViewModelProvider;

    private Provider<JoinHalaqohViewModel> joinHalaqohViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<SubmissionsViewModel> submissionsViewModelProvider;

    private Provider<TajwidMaterialsViewModel> tajwidMaterialsViewModelProvider;

    private Provider<TaskViewModel> taskViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private ChatRepository chatRepository() {
      return new ChatRepository(singletonCImpl.provideTajwidApiServiceProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.chatViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.createTaskViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.feedbackViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.gradingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.halaqohDetailSantriViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.halaqohListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.halaqohViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.homeGuruViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.homeSantriViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.joinHalaqohViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.submissionsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.tajwidMaterialsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
      this.taskViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 14);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(15).put(LazyClassKeyProvider.com_tajwidmonitor_ui_auth_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_chat_ChatViewModel, ((Provider) chatViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_CreateTaskViewModel, ((Provider) createTaskViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_FeedbackViewModel, ((Provider) feedbackViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_GradingViewModel, ((Provider) gradingViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_HalaqohDetailSantriViewModel, ((Provider) halaqohDetailSantriViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_HalaqohListViewModel, ((Provider) halaqohListViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_HalaqohViewModel, ((Provider) halaqohViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_HomeGuruViewModel, ((Provider) homeGuruViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_HomeSantriViewModel, ((Provider) homeSantriViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_JoinHalaqohViewModel, ((Provider) joinHalaqohViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_guru_SubmissionsViewModel, ((Provider) submissionsViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_shared_TajwidMaterialsViewModel, ((Provider) tajwidMaterialsViewModelProvider)).put(LazyClassKeyProvider.com_tajwidmonitor_ui_santri_TaskViewModel, ((Provider) taskViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_tajwidmonitor_ui_santri_HomeSantriViewModel = "com.tajwidmonitor.ui.santri.HomeSantriViewModel";

      static String com_tajwidmonitor_ui_guru_HalaqohListViewModel = "com.tajwidmonitor.ui.guru.HalaqohListViewModel";

      static String com_tajwidmonitor_ui_auth_AuthViewModel = "com.tajwidmonitor.ui.auth.AuthViewModel";

      static String com_tajwidmonitor_ui_chat_ChatViewModel = "com.tajwidmonitor.ui.chat.ChatViewModel";

      static String com_tajwidmonitor_ui_guru_HomeGuruViewModel = "com.tajwidmonitor.ui.guru.HomeGuruViewModel";

      static String com_tajwidmonitor_ui_santri_TaskViewModel = "com.tajwidmonitor.ui.santri.TaskViewModel";

      static String com_tajwidmonitor_ui_santri_JoinHalaqohViewModel = "com.tajwidmonitor.ui.santri.JoinHalaqohViewModel";

      static String com_tajwidmonitor_ui_guru_CreateTaskViewModel = "com.tajwidmonitor.ui.guru.CreateTaskViewModel";

      static String com_tajwidmonitor_ui_santri_ProfileViewModel = "com.tajwidmonitor.ui.santri.ProfileViewModel";

      static String com_tajwidmonitor_ui_guru_GradingViewModel = "com.tajwidmonitor.ui.guru.GradingViewModel";

      static String com_tajwidmonitor_ui_santri_HalaqohDetailSantriViewModel = "com.tajwidmonitor.ui.santri.HalaqohDetailSantriViewModel";

      static String com_tajwidmonitor_ui_santri_FeedbackViewModel = "com.tajwidmonitor.ui.santri.FeedbackViewModel";

      static String com_tajwidmonitor_ui_shared_TajwidMaterialsViewModel = "com.tajwidmonitor.ui.shared.TajwidMaterialsViewModel";

      static String com_tajwidmonitor_ui_guru_HalaqohViewModel = "com.tajwidmonitor.ui.guru.HalaqohViewModel";

      static String com_tajwidmonitor_ui_guru_SubmissionsViewModel = "com.tajwidmonitor.ui.guru.SubmissionsViewModel";

      @KeepFieldType
      HomeSantriViewModel com_tajwidmonitor_ui_santri_HomeSantriViewModel2;

      @KeepFieldType
      HalaqohListViewModel com_tajwidmonitor_ui_guru_HalaqohListViewModel2;

      @KeepFieldType
      AuthViewModel com_tajwidmonitor_ui_auth_AuthViewModel2;

      @KeepFieldType
      ChatViewModel com_tajwidmonitor_ui_chat_ChatViewModel2;

      @KeepFieldType
      HomeGuruViewModel com_tajwidmonitor_ui_guru_HomeGuruViewModel2;

      @KeepFieldType
      TaskViewModel com_tajwidmonitor_ui_santri_TaskViewModel2;

      @KeepFieldType
      JoinHalaqohViewModel com_tajwidmonitor_ui_santri_JoinHalaqohViewModel2;

      @KeepFieldType
      CreateTaskViewModel com_tajwidmonitor_ui_guru_CreateTaskViewModel2;

      @KeepFieldType
      ProfileViewModel com_tajwidmonitor_ui_santri_ProfileViewModel2;

      @KeepFieldType
      GradingViewModel com_tajwidmonitor_ui_guru_GradingViewModel2;

      @KeepFieldType
      HalaqohDetailSantriViewModel com_tajwidmonitor_ui_santri_HalaqohDetailSantriViewModel2;

      @KeepFieldType
      FeedbackViewModel com_tajwidmonitor_ui_santri_FeedbackViewModel2;

      @KeepFieldType
      TajwidMaterialsViewModel com_tajwidmonitor_ui_shared_TajwidMaterialsViewModel2;

      @KeepFieldType
      HalaqohViewModel com_tajwidmonitor_ui_guru_HalaqohViewModel2;

      @KeepFieldType
      SubmissionsViewModel com_tajwidmonitor_ui_guru_SubmissionsViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.tajwidmonitor.ui.auth.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.authRepositoryProvider.get());

          case 1: // com.tajwidmonitor.ui.chat.ChatViewModel 
          return (T) new ChatViewModel(viewModelCImpl.chatRepository(), singletonCImpl.authRepositoryProvider.get());

          case 2: // com.tajwidmonitor.ui.guru.CreateTaskViewModel 
          return (T) new CreateTaskViewModel(singletonCImpl.taskRepositoryProvider.get(), viewModelCImpl.savedStateHandle);

          case 3: // com.tajwidmonitor.ui.santri.FeedbackViewModel 
          return (T) new FeedbackViewModel(singletonCImpl.submissionRepositoryProvider.get());

          case 4: // com.tajwidmonitor.ui.guru.GradingViewModel 
          return (T) new GradingViewModel(singletonCImpl.submissionRepositoryProvider.get());

          case 5: // com.tajwidmonitor.ui.santri.HalaqohDetailSantriViewModel 
          return (T) new HalaqohDetailSantriViewModel(singletonCImpl.halaqohRepositoryProvider.get(), viewModelCImpl.savedStateHandle);

          case 6: // com.tajwidmonitor.ui.guru.HalaqohListViewModel 
          return (T) new HalaqohListViewModel(singletonCImpl.halaqohRepositoryProvider.get());

          case 7: // com.tajwidmonitor.ui.guru.HalaqohViewModel 
          return (T) new HalaqohViewModel(singletonCImpl.halaqohRepositoryProvider.get(), viewModelCImpl.savedStateHandle);

          case 8: // com.tajwidmonitor.ui.guru.HomeGuruViewModel 
          return (T) new HomeGuruViewModel(singletonCImpl.authRepositoryProvider.get(), singletonCImpl.dashboardRepositoryProvider.get());

          case 9: // com.tajwidmonitor.ui.santri.HomeSantriViewModel 
          return (T) new HomeSantriViewModel(singletonCImpl.authRepositoryProvider.get(), singletonCImpl.halaqohRepositoryProvider.get(), singletonCImpl.taskRepositoryProvider.get());

          case 10: // com.tajwidmonitor.ui.santri.JoinHalaqohViewModel 
          return (T) new JoinHalaqohViewModel(singletonCImpl.halaqohRepositoryProvider.get());

          case 11: // com.tajwidmonitor.ui.santri.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.authRepositoryProvider.get());

          case 12: // com.tajwidmonitor.ui.guru.SubmissionsViewModel 
          return (T) new SubmissionsViewModel(singletonCImpl.submissionRepositoryProvider.get());

          case 13: // com.tajwidmonitor.ui.shared.TajwidMaterialsViewModel 
          return (T) new TajwidMaterialsViewModel(singletonCImpl.materialRepositoryProvider.get());

          case 14: // com.tajwidmonitor.ui.santri.TaskViewModel 
          return (T) new TaskViewModel(singletonCImpl.taskRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends TajwidMonitorApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends TajwidMonitorApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends TajwidMonitorApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<TokenManager> provideTokenManagerProvider;

    private Provider<AuthInterceptor> provideAuthInterceptorProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Moshi> provideMoshiProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<TajwidApiService> provideTajwidApiServiceProvider;

    private Provider<AuthRepository> authRepositoryProvider;

    private Provider<StatusCheckWorker_AssistedFactory> statusCheckWorker_AssistedFactoryProvider;

    private Provider<TaskRepository> taskRepositoryProvider;

    private Provider<SubmissionRepository> submissionRepositoryProvider;

    private Provider<HalaqohRepository> halaqohRepositoryProvider;

    private Provider<DashboardRepository> dashboardRepositoryProvider;

    private Provider<MaterialRepository> materialRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf(
        ) {
      return Collections.<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>>singletonMap("com.tajwidmonitor.worker.StatusCheckWorker", ((Provider) statusCheckWorker_AssistedFactoryProvider));
    }

    private HiltWorkerFactory hiltWorkerFactory() {
      return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideTokenManagerProvider = DoubleCheck.provider(new SwitchingProvider<TokenManager>(singletonCImpl, 6));
      this.provideAuthInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<AuthInterceptor>(singletonCImpl, 5));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 4));
      this.provideMoshiProvider = DoubleCheck.provider(new SwitchingProvider<Moshi>(singletonCImpl, 7));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 3));
      this.provideTajwidApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<TajwidApiService>(singletonCImpl, 2));
      this.authRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 1));
      this.statusCheckWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<StatusCheckWorker_AssistedFactory>(singletonCImpl, 0));
      this.taskRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<TaskRepository>(singletonCImpl, 8));
      this.submissionRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SubmissionRepository>(singletonCImpl, 9));
      this.halaqohRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<HalaqohRepository>(singletonCImpl, 10));
      this.dashboardRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<DashboardRepository>(singletonCImpl, 11));
      this.materialRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MaterialRepository>(singletonCImpl, 12));
    }

    @Override
    public void injectTajwidMonitorApp(TajwidMonitorApp tajwidMonitorApp) {
      injectTajwidMonitorApp2(tajwidMonitorApp);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private TajwidMonitorApp injectTajwidMonitorApp2(TajwidMonitorApp instance) {
      TajwidMonitorApp_MembersInjector.injectWorkerFactory(instance, hiltWorkerFactory());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.tajwidmonitor.worker.StatusCheckWorker_AssistedFactory 
          return (T) new StatusCheckWorker_AssistedFactory() {
            @Override
            public StatusCheckWorker create(Context appContext, WorkerParameters workerParams) {
              return new StatusCheckWorker(appContext, workerParams, singletonCImpl.authRepositoryProvider.get());
            }
          };

          case 1: // com.tajwidmonitor.data.repository.AuthRepository 
          return (T) new AuthRepository(singletonCImpl.provideTajwidApiServiceProvider.get(), singletonCImpl.provideTokenManagerProvider.get());

          case 2: // com.tajwidmonitor.data.api.TajwidApiService 
          return (T) NetworkModule_ProvideTajwidApiServiceFactory.provideTajwidApiService(singletonCImpl.provideRetrofitProvider.get());

          case 3: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideMoshiProvider.get());

          case 4: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.provideAuthInterceptorProvider.get());

          case 5: // com.tajwidmonitor.data.api.AuthInterceptor 
          return (T) NetworkModule_ProvideAuthInterceptorFactory.provideAuthInterceptor(singletonCImpl.provideTokenManagerProvider.get());

          case 6: // com.tajwidmonitor.data.local.TokenManager 
          return (T) NetworkModule_ProvideTokenManagerFactory.provideTokenManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 7: // com.squareup.moshi.Moshi 
          return (T) NetworkModule_ProvideMoshiFactory.provideMoshi();

          case 8: // com.tajwidmonitor.data.repository.TaskRepository 
          return (T) new TaskRepository(singletonCImpl.provideTajwidApiServiceProvider.get());

          case 9: // com.tajwidmonitor.data.repository.SubmissionRepository 
          return (T) new SubmissionRepository(singletonCImpl.provideTajwidApiServiceProvider.get());

          case 10: // com.tajwidmonitor.data.repository.HalaqohRepository 
          return (T) new HalaqohRepository(singletonCImpl.provideTajwidApiServiceProvider.get());

          case 11: // com.tajwidmonitor.data.repository.DashboardRepository 
          return (T) new DashboardRepository(singletonCImpl.provideTajwidApiServiceProvider.get());

          case 12: // com.tajwidmonitor.data.repository.MaterialRepository 
          return (T) new MaterialRepository(singletonCImpl.provideTajwidApiServiceProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}

package com.lapka.feature.login.domain.usecase;

import com.lapka.base.dispatchers.DispatcherProvider;
import com.lapka.feature.login.domain.repository.LoginRepository;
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
public final class LoginUseCase_Factory implements Factory<LoginUseCase> {
  private final Provider<LoginRepository> repositoryProvider;

  private final Provider<DispatcherProvider> dispatchersProvider;

  public LoginUseCase_Factory(Provider<LoginRepository> repositoryProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    this.repositoryProvider = repositoryProvider;
    this.dispatchersProvider = dispatchersProvider;
  }

  @Override
  public LoginUseCase get() {
    return newInstance(repositoryProvider.get(), dispatchersProvider.get());
  }

  public static LoginUseCase_Factory create(Provider<LoginRepository> repositoryProvider,
      Provider<DispatcherProvider> dispatchersProvider) {
    return new LoginUseCase_Factory(repositoryProvider, dispatchersProvider);
  }

  public static LoginUseCase newInstance(LoginRepository repository,
      DispatcherProvider dispatchers) {
    return new LoginUseCase(repository, dispatchers);
  }
}

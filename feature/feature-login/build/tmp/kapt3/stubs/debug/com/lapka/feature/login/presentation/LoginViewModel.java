package com.lapka.feature.login.presentation;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\tH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/lapka/feature/login/presentation/LoginViewModel;", "Lcom/lapka/base/mvi/BaseViewModel;", "Lcom/lapka/feature/login/presentation/LoginState;", "Lcom/lapka/feature/login/presentation/LoginIntent;", "Lcom/lapka/feature/login/presentation/LoginEffect;", "loginUseCase", "Lcom/lapka/feature/login/domain/usecase/LoginUseCase;", "(Lcom/lapka/feature/login/domain/usecase/LoginUseCase;)V", "onIntent", "", "intent", "performLogin", "feature-login_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class LoginViewModel extends com.lapka.base.mvi.BaseViewModel<com.lapka.feature.login.presentation.LoginState, com.lapka.feature.login.presentation.LoginIntent, com.lapka.feature.login.presentation.LoginEffect> {
    @org.jetbrains.annotations.NotNull()
    private final com.lapka.feature.login.domain.usecase.LoginUseCase loginUseCase = null;
    
    @javax.inject.Inject()
    public LoginViewModel(@org.jetbrains.annotations.NotNull()
    com.lapka.feature.login.domain.usecase.LoginUseCase loginUseCase) {
        super(null);
    }
    
    @java.lang.Override()
    public void onIntent(@org.jetbrains.annotations.NotNull()
    com.lapka.feature.login.presentation.LoginIntent intent) {
    }
    
    private final void performLogin() {
    }
}
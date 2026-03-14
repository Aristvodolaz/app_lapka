package com.lapka.feature.login.data;

/**
 * Stub implementation of LoginRepository so Hilt can provide it.
 * Replace with real API call when backend is ready.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/lapka/feature/login/data/DefaultLoginRepository;", "Lcom/lapka/feature/login/domain/repository/LoginRepository;", "()V", "login", "Lcom/lapka/base/result/Result;", "", "Lcom/lapka/base/result/DataError$Network;", "email", "", "pass", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "feature-login_debug"})
public final class DefaultLoginRepository implements com.lapka.feature.login.domain.repository.LoginRepository {
    
    @javax.inject.Inject()
    public DefaultLoginRepository() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object login(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String pass, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.lapka.base.result.Result<kotlin.Unit, ? extends com.lapka.base.result.DataError.Network>> $completion) {
        return null;
    }
}
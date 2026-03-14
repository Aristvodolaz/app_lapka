package com.lapka.feature.login.domain.usecase;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001:\u0001\u000eB\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/lapka/feature/login/domain/usecase/LoginUseCase;", "Lcom/lapka/base/usecase/BaseUseCase;", "Lcom/lapka/feature/login/domain/usecase/LoginUseCase$Params;", "Lcom/lapka/base/result/Result;", "", "Lcom/lapka/base/result/DataError$Network;", "repository", "Lcom/lapka/feature/login/domain/repository/LoginRepository;", "dispatchers", "Lcom/lapka/base/dispatchers/DispatcherProvider;", "(Lcom/lapka/feature/login/domain/repository/LoginRepository;Lcom/lapka/base/dispatchers/DispatcherProvider;)V", "execute", "parameters", "(Lcom/lapka/feature/login/domain/usecase/LoginUseCase$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Params", "feature-login_debug"})
public final class LoginUseCase extends com.lapka.base.usecase.BaseUseCase<com.lapka.feature.login.domain.usecase.LoginUseCase.Params, com.lapka.base.result.Result<? extends kotlin.Unit, ? extends com.lapka.base.result.DataError.Network>> {
    @org.jetbrains.annotations.NotNull()
    private final com.lapka.feature.login.domain.repository.LoginRepository repository = null;
    
    @javax.inject.Inject()
    public LoginUseCase(@org.jetbrains.annotations.NotNull()
    com.lapka.feature.login.domain.repository.LoginRepository repository, @org.jetbrains.annotations.NotNull()
    com.lapka.base.dispatchers.DispatcherProvider dispatchers) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    protected java.lang.Object execute(@org.jetbrains.annotations.NotNull()
    com.lapka.feature.login.domain.usecase.LoginUseCase.Params parameters, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.lapka.base.result.Result<kotlin.Unit, ? extends com.lapka.base.result.DataError.Network>> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Lcom/lapka/feature/login/domain/usecase/LoginUseCase$Params;", "", "email", "", "pass", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPass", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "feature-login_debug"})
    public static final class Params {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String email = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String pass = null;
        
        public Params(@org.jetbrains.annotations.NotNull()
        java.lang.String email, @org.jetbrains.annotations.NotNull()
        java.lang.String pass) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getEmail() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getPass() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.lapka.feature.login.domain.usecase.LoginUseCase.Params copy(@org.jetbrains.annotations.NotNull()
        java.lang.String email, @org.jetbrains.annotations.NotNull()
        java.lang.String pass) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}
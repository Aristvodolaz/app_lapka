package com.lapka.base.usecase;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u0000H\u00a4@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0086B\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/lapka/base/usecase/BaseUseCase;", "P", "R", "", "dispatcherProvider", "Lcom/lapka/base/dispatchers/DispatcherProvider;", "(Lcom/lapka/base/dispatchers/DispatcherProvider;)V", "execute", "params", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "base_debug"})
public abstract class BaseUseCase<P extends java.lang.Object, R extends java.lang.Object> {
    @org.jetbrains.annotations.NotNull()
    private final com.lapka.base.dispatchers.DispatcherProvider dispatcherProvider = null;
    
    public BaseUseCase(@org.jetbrains.annotations.NotNull()
    com.lapka.base.dispatchers.DispatcherProvider dispatcherProvider) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object invoke(P params, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super R> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    protected abstract java.lang.Object execute(P params, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super R> $completion);
}
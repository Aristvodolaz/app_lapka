package com.lapka.base.result;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\n\b\u0001\u0010\u0002 \u0001*\u00020\u00032\u00020\u0004:\u0002\u0005\u0006\u0082\u0001\u0002\u0007\b\u00a8\u0006\t"}, d2 = {"Lcom/lapka/base/result/Result;", "D", "E", "Lcom/lapka/base/result/RootError;", "", "Error", "Success", "Lcom/lapka/base/result/Result$Error;", "Lcom/lapka/base/result/Result$Success;", "base_debug"})
public abstract interface Result<D extends java.lang.Object, E extends com.lapka.base.result.RootError> {
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u0001*\n\b\u0003\u0010\u0002 \u0001*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0003\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\n\u001a\u00028\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0013\u0010\u0005\u001a\u00028\u0003\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0015"}, d2 = {"Lcom/lapka/base/result/Result$Error;", "D", "E", "Lcom/lapka/base/result/RootError;", "Lcom/lapka/base/result/Result;", "error", "(Lcom/lapka/base/result/RootError;)V", "getError", "()Lcom/lapka/base/result/RootError;", "Lcom/lapka/base/result/RootError;", "component1", "copy", "(Lcom/lapka/base/result/RootError;)Lcom/lapka/base/result/Result$Error;", "equals", "", "other", "", "hashCode", "", "toString", "", "base_debug"})
    public static final class Error<D extends java.lang.Object, E extends com.lapka.base.result.RootError> implements com.lapka.base.result.Result<D, E> {
        @org.jetbrains.annotations.NotNull()
        private final E error = null;
        
        public Error(@org.jetbrains.annotations.NotNull()
        E error) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final E getError() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final E component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.lapka.base.result.Result.Error<D, E> copy(@org.jetbrains.annotations.NotNull()
        E error) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u0001*\n\b\u0003\u0010\u0002 \u0001*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0002\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\n\u001a\u00028\u0002H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\b\b\u0002\u0010\u0005\u001a\u00028\u0002H\u00c6\u0001\u00a2\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0013\u0010\u0005\u001a\u00028\u0002\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0015"}, d2 = {"Lcom/lapka/base/result/Result$Success;", "D", "E", "Lcom/lapka/base/result/RootError;", "Lcom/lapka/base/result/Result;", "data", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/lapka/base/result/Result$Success;", "equals", "", "other", "", "hashCode", "", "toString", "", "base_debug"})
    public static final class Success<D extends java.lang.Object, E extends com.lapka.base.result.RootError> implements com.lapka.base.result.Result<D, E> {
        private final D data = null;
        
        public Success(D data) {
            super();
        }
        
        public final D getData() {
            return null;
        }
        
        public final D component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.lapka.base.result.Result.Success<D, E> copy(D data) {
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
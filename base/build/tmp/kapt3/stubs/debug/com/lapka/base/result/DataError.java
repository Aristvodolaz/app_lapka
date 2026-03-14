package com.lapka.base.result;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/lapka/base/result/DataError;", "Lcom/lapka/base/result/RootError;", "Local", "Network", "Lcom/lapka/base/result/DataError$Local;", "Lcom/lapka/base/result/DataError$Network;", "base_debug"})
public abstract interface DataError extends com.lapka.base.result.RootError {
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/lapka/base/result/DataError$Local;", "", "Lcom/lapka/base/result/DataError;", "(Ljava/lang/String;I)V", "DISK_FULL", "UNKNOWN", "base_debug"})
    public static enum Local implements com.lapka.base.result.DataError {
        /*public static final*/ DISK_FULL /* = new DISK_FULL() */,
        /*public static final*/ UNKNOWN /* = new UNKNOWN() */;
        
        Local() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.lapka.base.result.DataError.Local> getEntries() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2 = {"Lcom/lapka/base/result/DataError$Network;", "", "Lcom/lapka/base/result/DataError;", "(Ljava/lang/String;I)V", "SERVICE_UNAVAILABLE", "CLIENT_ERROR", "SERVER_ERROR", "SERIALIZATION", "UNKNOWN", "base_debug"})
    public static enum Network implements com.lapka.base.result.DataError {
        /*public static final*/ SERVICE_UNAVAILABLE /* = new SERVICE_UNAVAILABLE() */,
        /*public static final*/ CLIENT_ERROR /* = new CLIENT_ERROR() */,
        /*public static final*/ SERVER_ERROR /* = new SERVER_ERROR() */,
        /*public static final*/ SERIALIZATION /* = new SERIALIZATION() */,
        /*public static final*/ UNKNOWN /* = new UNKNOWN() */;
        
        Network() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.lapka.base.result.DataError.Network> getEntries() {
            return null;
        }
    }
}
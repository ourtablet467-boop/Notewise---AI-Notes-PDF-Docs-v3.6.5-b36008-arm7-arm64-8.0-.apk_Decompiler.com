package h00;

import io.grpc.StatusRuntimeException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w3 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        throw new StatusRuntimeException(f00.k1.d(th2).g("Uncaught exception in the SynchronizationContext. Re-thrown."));
    }
}

package rm;

import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f38324d;

    public k() {
        Intrinsics.checkNotNullParameter("LibGlobalFetchLib", "namespace");
        this.f38321a = new Object();
        HandlerThread handlerThread = new HandlerThread("LibGlobalFetchLib");
        handlerThread.start();
        this.f38324d = new Handler(handlerThread.getLooper());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a() {
        synchronized (this.f38321a) {
            try {
                if (!this.f38322b) {
                    this.f38322b = true;
                    try {
                        this.f38324d.removeCallbacksAndMessages(null);
                        this.f38324d.getLooper().quit();
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(Function0 runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        synchronized (this.f38321a) {
            try {
                if (!this.f38322b) {
                    this.f38324d.post(new com.revenuecat.purchases.common.diagnostics.a(6, runnable));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(k.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.tonyodev.fetch2core.HandlerWrapper");
        ((k) obj).getClass();
        return Intrinsics.areEqual("LibGlobalFetchLib", "LibGlobalFetchLib");
    }

    public final int hashCode() {
        return -1521653773;
    }
}

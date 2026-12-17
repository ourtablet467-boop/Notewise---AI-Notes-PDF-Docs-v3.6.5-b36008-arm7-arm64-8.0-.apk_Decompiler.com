package nm;

import com.google.android.gms.internal.mlkit_vision_digital_ink.qw;
import g60.u;
import im.g;
import im.i;
import java.io.Closeable;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import rm.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f30786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f30787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final lm.a f30788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pm.a f30789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f30790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qw f30791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f30792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f30793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile g f30794j;
    public volatile boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f30795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile long f30796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f30797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h3.b f30798o;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public c(k handlerWrapper, a downloadProvider, lm.a downloadManager, pm.a networkInfoProvider, u logger, qw listenerCoordinator, i prioritySort) {
        Intrinsics.checkNotNullParameter(handlerWrapper, "handlerWrapper");
        Intrinsics.checkNotNullParameter(downloadProvider, "downloadProvider");
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        Intrinsics.checkNotNullParameter(networkInfoProvider, "networkInfoProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(listenerCoordinator, "listenerCoordinator");
        Intrinsics.checkNotNullParameter("LibGlobalFetchLib", "namespace");
        Intrinsics.checkNotNullParameter(prioritySort, "prioritySort");
        this.f30786b = handlerWrapper;
        this.f30787c = downloadProvider;
        this.f30788d = downloadManager;
        this.f30789e = networkInfoProvider;
        this.f30790f = logger;
        this.f30791g = listenerCoordinator;
        this.f30792h = prioritySort;
        this.f30793i = new Object();
        this.f30794j = g.GLOBAL_OFF;
        this.f30795l = true;
        this.f30796m = 500L;
        b networkChangeListener = new b(this);
        this.f30797n = networkChangeListener;
        Intrinsics.checkNotNullParameter(networkChangeListener, "networkChangeListener");
        synchronized (networkInfoProvider.f35459c) {
            try {
                ((HashSet) networkInfoProvider.f35460d).add(networkChangeListener);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f30798o = new h3.b(this, 29);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f30793i) {
            try {
                pm.a aVar = this.f30789e;
                b networkChangeListener = this.f30797n;
                aVar.getClass();
                Intrinsics.checkNotNullParameter(networkChangeListener, "networkChangeListener");
                synchronized (aVar.f35459c) {
                    try {
                        ((HashSet) aVar.f35460d).remove(networkChangeListener);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final boolean s() {
        return (this.f30795l || this.k) ? false : true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void t() {
        k kVar = this.f30786b;
        h3.b runnable = this.f30798o;
        long j11 = this.f30796m;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        synchronized (kVar.f38321a) {
            try {
                if (!kVar.f38322b) {
                    kVar.f38324d.postDelayed(runnable, j11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void u() {
        synchronized (this.f30793i) {
            try {
                this.f30796m = 500L;
                z();
                t();
                this.f30790f.c("PriorityIterator backoffTime reset to " + this.f30796m + " milliseconds");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void w() {
        synchronized (this.f30793i) {
            try {
                u();
                this.f30795l = false;
                this.k = false;
                t();
                this.f30790f.getClass();
                Intrinsics.checkNotNullParameter("PriorityIterator started", "message");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void z() {
        k kVar = this.f30786b;
        h3.b runnable = this.f30798o;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        synchronized (kVar.f38321a) {
            try {
                if (!kVar.f38322b) {
                    kVar.f38324d.removeCallbacks(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

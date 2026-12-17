package bh;

import androidx.lifecycle.k0;
import androidx.lifecycle.n;
import androidx.lifecycle.v;
import com.google.android.gms.internal.p000firebaseauthapi.u;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Closeable, v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f3217f = new u("MobileVisionBase", "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f3218b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yg.e f3219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CancellationTokenSource f3220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f3221e;

    public a(yg.e eVar, Executor executor) {
        this.f3219c = eVar;
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        this.f3220d = cancellationTokenSource;
        this.f3221e = executor;
        ((AtomicInteger) eVar.f21908c).incrementAndGet();
        eVar.e(executor, e.f3227b, cancellationTokenSource.getToken()).addOnFailureListener(f.f3228a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized Task b(ah.a aVar) {
        try {
            e0.h(aVar, "InputImage can not be null");
            if (this.f3218b.get()) {
                return Tasks.forException(new MlKitException("This detector is already closed!", 14));
            }
            if (aVar.f391b < 32 || aVar.f392c < 32) {
                return Tasks.forException(new MlKitException("InputImage width and height should be at least 32!", 3));
            }
            return this.f3219c.e(this.f3221e, new d(0, this, aVar), this.f3220d.getToken());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @k0(n.ON_DESTROY)
    public synchronized void close() {
        try {
            if (this.f3218b.getAndSet(true)) {
                return;
            }
            this.f3220d.cancel();
            this.f3219c.t(this.f3221e);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

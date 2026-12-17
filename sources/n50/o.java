package n50;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f29861c = AtomicIntegerFieldUpdater.newUpdater(o.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public o(n nVar, Throwable th2, boolean z5) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + nVar + " was cancelled normally");
        }
        super(th2, z5);
        this._resumed$volatile = 0;
    }
}

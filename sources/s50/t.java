package s50;

import com.huawei.hms.network.embedded.va;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import n50.v1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t extends b implements v1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f38984d = AtomicIntegerFieldUpdater.newUpdater(t.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38985c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public t(long j11, t tVar, int i11) {
        super(tVar);
        this.f38985c = j11;
        this.cleanedAndPointers$volatile = i11 << 16;
    }

    @Override // s50.b
    public final boolean d() {
        return f38984d.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return f38984d.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i11, t40.i iVar);

    public final void i() {
        if (f38984d.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f38984d;
            i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, va.f14034h + i11));
        return true;
    }
}

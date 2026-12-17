package l60;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class f extends m0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a8.a f27171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static f f27172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ReentrantLock f27173j;
    public static final Condition k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f27174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f27175m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27177f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f27178g;

    static {
        a8.a aVar = new a8.a((char) 0, 15);
        aVar.f195d = new f[8];
        f27171h = aVar;
        ReentrantLock reentrantLock = new ReentrantLock();
        f27173j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f27174l = millis;
        f27175m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void j() {
        long j11 = this.f27213c;
        boolean z5 = this.f27211a;
        if (j11 != 0 || z5) {
            ReentrantLock reentrantLock = f27173j;
            reentrantLock.lock();
            try {
                if (this.f27176e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f27176e = 1;
                p30.c.b(this, j11, z5);
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public final boolean k() {
        ReentrantLock reentrantLock = f27173j;
        reentrantLock.lock();
        try {
            int i11 = this.f27176e;
            this.f27176e = 0;
            if (i11 != 1) {
                return i11 == 2;
            }
            f27171h.s(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void l() {
    }
}

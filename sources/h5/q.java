package h5;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f21935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f21936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f21937d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f21939f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f21934a = new ReentrantLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ReentrantLock f21938e = new ReentrantLock();

    public q(int i11) {
        this.f21935b = new long[i11];
        this.f21936c = new boolean[i11];
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean a(int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f21934a;
        reentrantLock.lock();
        try {
            boolean z5 = false;
            for (int i11 : tableIds) {
                long[] jArr = this.f21935b;
                long j11 = jArr[i11];
                jArr[i11] = 1 + j11;
                if (j11 == 0) {
                    this.f21937d = true;
                    z5 = true;
                }
            }
            boolean z11 = z5 || this.f21937d || this.f21939f;
            reentrantLock.unlock();
            return z11;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean b(int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f21934a;
        reentrantLock.lock();
        try {
            boolean z5 = false;
            for (int i11 : tableIds) {
                long[] jArr = this.f21935b;
                long j11 = jArr[i11];
                jArr[i11] = j11 - 1;
                if (j11 == 1) {
                    this.f21937d = true;
                    z5 = true;
                }
            }
            return z5 || this.f21937d || this.f21939f;
        } finally {
            reentrantLock.unlock();
        }
    }
}

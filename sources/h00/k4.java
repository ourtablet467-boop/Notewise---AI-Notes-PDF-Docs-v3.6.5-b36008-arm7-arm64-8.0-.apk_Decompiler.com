package h00;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f21160d;

    public k4(float f10, float f11) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f21160d = atomicInteger;
        this.f21159c = (int) (f11 * 1000.0f);
        int i11 = (int) (f10 * 1000.0f);
        this.f21157a = i11;
        this.f21158b = i11 / 2;
        atomicInteger.set(i11);
    }

    public final boolean a() {
        AtomicInteger atomicInteger;
        int i11;
        int i12;
        do {
            atomicInteger = this.f21160d;
            i11 = atomicInteger.get();
            if (i11 == 0) {
                return false;
            }
            i12 = i11 - 1000;
        } while (!atomicInteger.compareAndSet(i11, Math.max(i12, 0)));
        return i12 > this.f21158b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4)) {
            return false;
        }
        k4 k4Var = (k4) obj;
        return this.f21157a == k4Var.f21157a && this.f21159c == k4Var.f21159c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21157a), Integer.valueOf(this.f21159c)});
    }
}

package e60;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f17844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17845b;

    @Override // e60.t0
    public final Object a() {
        long[] storage = Arrays.copyOf(this.f17844a, this.f17845b);
        Intrinsics.checkNotNullExpressionValue(storage, "copyOf(...)");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new o40.s(storage);
    }

    @Override // e60.t0
    public final void b(int i11) {
        long[] jArr = this.f17844a;
        if (jArr.length < i11) {
            int length = jArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            long[] storage = Arrays.copyOf(jArr, i11);
            Intrinsics.checkNotNullExpressionValue(storage, "copyOf(...)");
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f17844a = storage;
        }
    }

    @Override // e60.t0
    public final int d() {
        return this.f17845b;
    }
}

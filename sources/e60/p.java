package e60;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f17865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17866b;

    @Override // e60.t0
    public final Object a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f17865a, this.f17866b);
        Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @Override // e60.t0
    public final void b(int i11) {
        double[] dArr = this.f17865a;
        if (dArr.length < i11) {
            int length = dArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            double[] dArrCopyOf = Arrays.copyOf(dArr, i11);
            Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
            this.f17865a = dArrCopyOf;
        }
    }

    @Override // e60.t0
    public final int d() {
        return this.f17866b;
    }
}

package e60;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f17912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17913b;

    @Override // e60.t0
    public final Object a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f17912a, this.f17913b);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @Override // e60.t0
    public final void b(int i11) {
        float[] fArr = this.f17912a;
        if (fArr.length < i11) {
            int length = fArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i11);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            this.f17912a = fArrCopyOf;
        }
    }

    @Override // e60.t0
    public final int d() {
        return this.f17913b;
    }
}

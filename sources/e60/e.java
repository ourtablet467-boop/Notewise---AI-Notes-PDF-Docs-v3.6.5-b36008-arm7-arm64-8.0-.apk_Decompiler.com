package e60;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean[] f17814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17815b;

    @Override // e60.t0
    public final Object a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f17814a, this.f17815b);
        Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @Override // e60.t0
    public final void b(int i11) {
        boolean[] zArr = this.f17814a;
        if (zArr.length < i11) {
            int length = zArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, i11);
            Intrinsics.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
            this.f17814a = zArrCopyOf;
        }
    }

    @Override // e60.t0
    public final int d() {
        return this.f17815b;
    }
}

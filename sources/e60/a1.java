package e60;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f17802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17803b;

    @Override // e60.t0
    public final Object a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f17802a, this.f17803b);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @Override // e60.t0
    public final void b(int i11) {
        short[] sArr = this.f17802a;
        if (sArr.length < i11) {
            int length = sArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i11);
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.f17802a = sArrCopyOf;
        }
    }

    @Override // e60.t0
    public final int d() {
        return this.f17803b;
    }
}

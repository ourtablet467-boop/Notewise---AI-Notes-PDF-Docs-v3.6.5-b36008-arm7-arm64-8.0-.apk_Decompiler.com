package e60;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f17846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17847b;

    @Override // e60.t0
    public final Object a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f17846a, this.f17847b);
        Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @Override // e60.t0
    public final void b(int i11) {
        char[] cArr = this.f17846a;
        if (cArr.length < i11) {
            int length = cArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i11);
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.f17846a = cArrCopyOf;
        }
    }

    @Override // e60.t0
    public final int d() {
        return this.f17847b;
    }
}

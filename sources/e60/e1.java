package e60;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f17817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17818b;

    @Override // e60.t0
    public final Object a() {
        byte[] storage = Arrays.copyOf(this.f17817a, this.f17818b);
        Intrinsics.checkNotNullExpressionValue(storage, "copyOf(...)");
        Intrinsics.checkNotNullParameter(storage, "storage");
        return new o40.o(storage);
    }

    @Override // e60.t0
    public final void b(int i11) {
        byte[] bArr = this.f17817a;
        if (bArr.length < i11) {
            int length = bArr.length * 2;
            if (i11 < length) {
                i11 = length;
            }
            byte[] storage = Arrays.copyOf(bArr, i11);
            Intrinsics.checkNotNullExpressionValue(storage, "copyOf(...)");
            Intrinsics.checkNotNullParameter(storage, "storage");
            this.f17817a = storage;
        }
    }

    @Override // e60.t0
    public final int d() {
        return this.f17818b;
    }
}

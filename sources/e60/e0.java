package e60;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f17816c;

    static {
        Intrinsics.checkNotNullParameter(IntCompanionObject.INSTANCE, "<this>");
        f17816c = new e0(f0.f17820a);
    }

    @Override // e60.a
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    @Override // e60.o, e60.a
    public final void f(d60.a decoder, int i11, Object obj) {
        d0 builder = (d0) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        int i12 = decoder.i(this.f17905b, i11);
        builder.getClass();
        builder.b(builder.d() + 1);
        int[] iArr = builder.f17810a;
        int i13 = builder.f17811b;
        builder.f17811b = i13 + 1;
        iArr[i13] = i12;
    }

    @Override // e60.a
    public final Object g(Object obj) {
        int[] bufferWithData = (int[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        d0 d0Var = new d0();
        d0Var.f17810a = bufferWithData;
        d0Var.f17811b = bufferWithData.length;
        d0Var.b(10);
        return d0Var;
    }

    @Override // e60.v0
    public final Object j() {
        return new int[0];
    }

    @Override // e60.v0
    public final void k(d60.b encoder, Object obj, int i11) {
        int[] content = (int[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.B(i12, content[i12], this.f17905b);
        }
    }
}

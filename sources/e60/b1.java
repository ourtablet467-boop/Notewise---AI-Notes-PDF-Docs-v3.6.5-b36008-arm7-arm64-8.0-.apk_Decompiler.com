package e60;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b1 f17805c;

    static {
        Intrinsics.checkNotNullParameter(ShortCompanionObject.INSTANCE, "<this>");
        f17805c = new b1(c1.f17807a);
    }

    @Override // e60.a
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @Override // e60.o, e60.a
    public final void f(d60.a decoder, int i11, Object obj) {
        a1 builder = (a1) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        short sH = decoder.h(this.f17905b, i11);
        builder.getClass();
        builder.b(builder.d() + 1);
        short[] sArr = builder.f17802a;
        int i12 = builder.f17803b;
        builder.f17803b = i12 + 1;
        sArr[i12] = sH;
    }

    @Override // e60.a
    public final Object g(Object obj) {
        short[] bufferWithData = (short[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        a1 a1Var = new a1();
        a1Var.f17802a = bufferWithData;
        a1Var.f17803b = bufferWithData.length;
        a1Var.b(10);
        return a1Var;
    }

    @Override // e60.v0
    public final Object j() {
        return new short[0];
    }

    @Override // e60.v0
    public final void k(d60.b encoder, Object obj, int i11) {
        short[] content = (short[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.t(this.f17905b, i12, content[i12]);
        }
    }
}

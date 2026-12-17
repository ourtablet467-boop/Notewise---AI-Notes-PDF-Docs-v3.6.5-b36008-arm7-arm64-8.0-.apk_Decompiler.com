package e60;

import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f17851c;

    static {
        Intrinsics.checkNotNullParameter(CharCompanionObject.INSTANCE, "<this>");
        f17851c = new m(n.f17856a);
    }

    @Override // e60.a
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    @Override // e60.o, e60.a
    public final void f(d60.a decoder, int i11, Object obj) {
        l builder = (l) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        char cE = decoder.E(this.f17905b, i11);
        builder.getClass();
        builder.b(builder.d() + 1);
        char[] cArr = builder.f17846a;
        int i12 = builder.f17847b;
        builder.f17847b = i12 + 1;
        cArr[i12] = cE;
    }

    @Override // e60.a
    public final Object g(Object obj) {
        char[] bufferWithData = (char[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        l lVar = new l();
        lVar.f17846a = bufferWithData;
        lVar.f17847b = bufferWithData.length;
        lVar.b(10);
        return lVar;
    }

    @Override // e60.v0
    public final Object j() {
        return new char[0];
    }

    @Override // e60.v0
    public final void k(d60.b encoder, Object obj, int i11) {
        char[] content = (char[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.o(this.f17905b, i12, content[i12]);
        }
    }
}

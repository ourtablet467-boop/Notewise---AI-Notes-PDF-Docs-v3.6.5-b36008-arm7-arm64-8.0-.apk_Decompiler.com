package e60;

import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f17834c;

    static {
        Intrinsics.checkNotNullParameter(ByteCompanionObject.INSTANCE, "<this>");
        f17834c = new i(j.f17837a);
    }

    @Override // e60.a
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    @Override // e60.o, e60.a
    public final void f(d60.a decoder, int i11, Object obj) {
        h builder = (h) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        byte bM = decoder.m(this.f17905b, i11);
        builder.getClass();
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f17829a;
        int i12 = builder.f17830b;
        builder.f17830b = i12 + 1;
        bArr[i12] = bM;
    }

    @Override // e60.a
    public final Object g(Object obj) {
        byte[] bufferWithData = (byte[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        h hVar = new h();
        hVar.f17829a = bufferWithData;
        hVar.f17830b = bufferWithData.length;
        hVar.b(10);
        return hVar;
    }

    @Override // e60.v0
    public final Object j() {
        return new byte[0];
    }

    @Override // e60.v0
    public final void k(d60.b encoder, Object obj, int i11) {
        byte[] content = (byte[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.v(this.f17905b, i12, content[i12]);
        }
    }
}

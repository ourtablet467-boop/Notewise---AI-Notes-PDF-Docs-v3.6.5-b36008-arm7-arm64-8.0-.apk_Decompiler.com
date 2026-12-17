package e60;

import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f17819c;

    static {
        Intrinsics.checkNotNullParameter(BooleanCompanionObject.INSTANCE, "<this>");
        f17819c = new f(g.f17823a);
    }

    @Override // e60.a
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    @Override // e60.o, e60.a
    public final void f(d60.a decoder, int i11, Object obj) {
        e builder = (e) obj;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean zP = decoder.p(this.f17905b, i11);
        builder.getClass();
        builder.b(builder.d() + 1);
        boolean[] zArr = builder.f17814a;
        int i12 = builder.f17815b;
        builder.f17815b = i12 + 1;
        zArr[i12] = zP;
    }

    @Override // e60.a
    public final Object g(Object obj) {
        boolean[] bufferWithData = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(bufferWithData, "<this>");
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        e eVar = new e();
        eVar.f17814a = bufferWithData;
        eVar.f17815b = bufferWithData.length;
        eVar.b(10);
        return eVar;
    }

    @Override // e60.v0
    public final Object j() {
        return new boolean[0];
    }

    @Override // e60.v0
    public final void k(d60.b encoder, Object obj, int i11) {
        boolean[] content = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.n(this.f17905b, i12, content[i12]);
        }
    }
}

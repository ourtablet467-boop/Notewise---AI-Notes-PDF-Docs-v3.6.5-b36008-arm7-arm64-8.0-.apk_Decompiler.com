package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f17820a = new f0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f17821b = new w0("kotlin.Int", c60.d.f4113g);

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Integer.valueOf(decoder.k());
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f17821b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.y(iIntValue);
    }
}

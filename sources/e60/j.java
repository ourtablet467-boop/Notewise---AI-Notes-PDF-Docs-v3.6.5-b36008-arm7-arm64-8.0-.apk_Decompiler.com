package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f17837a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f17838b = new w0("kotlin.Byte", c60.d.f4109c);

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Byte.valueOf(decoder.z());
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f17838b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.l(bByteValue);
    }
}

package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f17919a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f17920b = new w0("kotlin.Float", c60.d.f4112f);

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Float.valueOf(decoder.B());
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f17920b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.p(fFloatValue);
    }
}

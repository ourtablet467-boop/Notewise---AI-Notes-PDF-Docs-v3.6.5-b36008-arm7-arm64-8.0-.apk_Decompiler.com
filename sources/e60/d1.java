package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d1 f17812a = new d1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f17813b = new w0("kotlin.String", c60.d.f4116j);

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.n();
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f17813b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        String value = (String) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.D(value);
    }
}

package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f17856a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f17857b = new w0("kotlin.Char", c60.d.f4110d);

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Character.valueOf(decoder.g());
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f17857b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        char cCharValue = ((Character) obj).charValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.s(cCharValue);
    }
}

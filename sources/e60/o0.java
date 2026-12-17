package e60;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f17862a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n0 f17863b = n0.f17858a;

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        throw new SerializationException("'kotlin.Nothing' does not have instances");
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f17863b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        Void value = (Void) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        throw new SerializationException("'kotlin.Nothing' cannot be serialized");
    }
}

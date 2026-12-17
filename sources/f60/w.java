package f60;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonDecodingException;
import la.z7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f19039a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c60.h f19040b = la.t.c("kotlinx.serialization.json.JsonNull", c60.m.f4137b, new c60.f[0], new c60.k(0));

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        z7.b(decoder);
        if (!decoder.q()) {
            return v.INSTANCE;
        }
        Intrinsics.checkNotNullParameter("Expected 'null' literal", "message");
        Intrinsics.checkNotNullParameter("Expected 'null' literal", "message");
        throw new JsonDecodingException("Expected 'null' literal");
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f19040b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        v value = (v) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        z7.a(encoder);
        encoder.f();
    }
}

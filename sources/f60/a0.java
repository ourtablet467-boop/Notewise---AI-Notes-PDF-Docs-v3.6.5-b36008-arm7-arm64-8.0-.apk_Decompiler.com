package f60;

import e60.d1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import la.z7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f19005a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f19006b = z.f19042b;

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        z7.b(decoder);
        ka.s.d(StringCompanionObject.INSTANCE);
        return new y((Map) ka.s.b(d1.f17812a, o.f19031a).deserialize(decoder));
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f19006b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        y value = (y) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        z7.a(encoder);
        ka.s.d(StringCompanionObject.INSTANCE);
        ka.s.b(d1.f17812a, o.f19031a).serialize(encoder, value);
    }
}

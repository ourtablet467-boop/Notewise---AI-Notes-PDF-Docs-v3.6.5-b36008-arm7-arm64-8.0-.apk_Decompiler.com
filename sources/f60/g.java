package f60;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import la.z7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f19017a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f19018b = f.f19014b;

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        z7.b(decoder);
        return new e((List) ka.s.a(o.f19031a).deserialize(decoder));
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f19018b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        e value = (e) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        z7.a(encoder);
        ka.s.a(o.f19031a).serialize(encoder, value);
    }
}

package e60;

import kotlin.jvm.internal.Intrinsics;
import ud.mSe.SRcMOMBVE;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f17876a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f17877b = new w0("kotlin.Double", c60.d.f4111e);

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f17877b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.h(dDoubleValue);
    }

    @Override // a60.a
    public final Object deserialize(d60.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, SRcMOMBVE.pqsTG);
        return Double.valueOf(cVar.D());
    }
}

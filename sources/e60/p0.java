package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a60.a f17867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0 f17868b;

    public p0(a60.a serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f17867a = serializer;
        this.f17868b = new y0(serializer.getDescriptor());
    }

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (decoder.q()) {
            return decoder.f(this.f17867a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && p0.class == obj.getClass() && Intrinsics.areEqual(this.f17867a, ((p0) obj).f17867a);
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return this.f17868b;
    }

    public final int hashCode() {
        return this.f17867a.hashCode();
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (obj == null) {
            encoder.f();
        } else {
            encoder.getClass();
            encoder.d(this.f17867a, obj);
        }
    }
}

package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a60.a f17806a;

    public c0(a60.a aVar) {
        this.f17806a = aVar;
    }

    @Override // e60.a0
    public final a60.a[] childSerializers() {
        return new a60.a[]{this.f17806a};
    }

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // e60.a0
    public final a60.a[] typeParametersSerializers() {
        return q0.f17873b;
    }
}

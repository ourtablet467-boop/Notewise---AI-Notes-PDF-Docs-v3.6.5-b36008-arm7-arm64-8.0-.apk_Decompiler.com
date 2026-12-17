package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17902b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(c60.f primitive) {
        super(primitive);
        Intrinsics.checkNotNullParameter(primitive, "primitive");
        this.f17902b = primitive.a() + "Array";
    }

    @Override // c60.f
    public final String a() {
        return this.f17902b;
    }
}

package e60;

import io.ably.lib.platform.Oq.tgIawRYiTG;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q1 implements a60.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q1 f17874b = new q1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f17875a = new w("kotlin.Unit", o40.w.f31517a);

    @Override // a60.a
    public final c60.f getDescriptor() {
        return this.f17875a.getDescriptor();
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        o40.w value = (o40.w) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f17875a.serialize(encoder, value);
    }

    @Override // a60.a
    public final Object deserialize(d60.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, tgIawRYiTG.TLs);
        this.f17875a.deserialize(cVar);
        return o40.w.f31517a;
    }
}

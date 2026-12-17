package e60;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a60.a f17861a;

    public o(a60.a aVar) {
        this.f17861a = aVar;
    }

    @Override // e60.a
    public void f(d60.a decoder, int i11, Object obj) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        i(i11, obj, decoder.x(getDescriptor(), i11, this.f17861a, null));
    }

    public abstract void i(int i11, Object obj, Object obj2);

    @Override // a60.a
    public void serialize(d60.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iD = d(obj);
        c60.f descriptor = getDescriptor();
        d60.b bVarC = encoder.C(descriptor, iD);
        Iterator itC = c(obj);
        for (int i11 = 0; i11 < iD; i11++) {
            bVarC.k(getDescriptor(), i11, this.f17861a, itC.next());
        }
        bVarC.c(descriptor);
    }
}

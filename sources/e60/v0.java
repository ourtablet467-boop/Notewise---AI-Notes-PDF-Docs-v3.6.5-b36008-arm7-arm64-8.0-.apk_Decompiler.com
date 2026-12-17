package e60;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v0 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u0 f17905b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(a60.a primitiveSerializer) {
        super(primitiveSerializer);
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        this.f17905b = new u0(primitiveSerializer.getDescriptor());
    }

    @Override // e60.a
    public final Object a() {
        return (t0) g(j());
    }

    @Override // e60.a
    public final int b(Object obj) {
        t0 t0Var = (t0) obj;
        Intrinsics.checkNotNullParameter(t0Var, "<this>");
        return t0Var.d();
    }

    @Override // e60.a
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // e60.a, a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return e(decoder);
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return this.f17905b;
    }

    @Override // e60.a
    public final Object h(Object obj) {
        t0 t0Var = (t0) obj;
        Intrinsics.checkNotNullParameter(t0Var, "<this>");
        return t0Var.a();
    }

    @Override // e60.o
    public final void i(int i11, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((t0) obj, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object j();

    public abstract void k(d60.b bVar, Object obj, int i11);

    @Override // e60.o, a60.a
    public final void serialize(d60.d encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iD = d(obj);
        u0 u0Var = this.f17905b;
        d60.b bVarC = encoder.C(u0Var, iD);
        k(bVarC, obj, iD);
        bVarC.c(u0Var);
    }
}

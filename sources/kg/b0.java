package kg;

import com.huawei.hms.network.embedded.q3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements e60.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f26283a;
    private static final c60.f descriptor;

    static {
        b0 b0Var = new b0();
        f26283a = b0Var;
        e60.s0 s0Var = new e60.s0("com.google.firebase.sessions.ProcessData", b0Var, 2);
        s0Var.k(q3.f13342l, false);
        s0Var.k("uuid", false);
        descriptor = s0Var;
    }

    @Override // e60.a0
    public final a60.a[] childSerializers() {
        return new a60.a[]{e60.f0.f17820a, e60.d1.f17812a};
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        c60.f fVar = descriptor;
        d60.a aVarA = decoder.a(fVar);
        String strR = null;
        boolean z5 = true;
        int i11 = 0;
        int i12 = 0;
        while (z5) {
            int iC = aVarA.C(fVar);
            if (iC == -1) {
                z5 = false;
            } else if (iC == 0) {
                i12 = aVarA.i(fVar, 0);
                i11 |= 1;
            } else {
                if (iC != 1) {
                    throw new UnknownFieldException(iC);
                }
                strR = aVarA.r(fVar, 1);
                i11 |= 2;
            }
        }
        aVarA.c(fVar);
        return new d0(i11, i12, strR);
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return descriptor;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        d0 value = (d0) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        c60.f fVar = descriptor;
        d60.b bVarA = encoder.a(fVar);
        bVarA.B(0, value.f26306a, fVar);
        bVarA.w(fVar, 1, value.f26307b);
        bVarA.c(fVar);
    }

    @Override // e60.a0
    public final a60.a[] typeParametersSerializers() {
        return e60.q0.f17873b;
    }
}

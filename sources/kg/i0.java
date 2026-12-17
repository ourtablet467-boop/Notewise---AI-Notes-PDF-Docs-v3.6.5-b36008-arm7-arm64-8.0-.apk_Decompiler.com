package kg;

import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i0 implements e60.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f26384a;
    private static final c60.f descriptor;

    @Override // e60.a0
    public final a60.a[] childSerializers() {
        return new a60.a[]{n0.f26412a, ka.s.c(i1.f26385a), ka.s.c((a60.a) k0.f26394d[2].getValue())};
    }

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        c60.f fVar = descriptor;
        d60.a aVarA = decoder.a(fVar);
        o40.e[] eVarArr = k0.f26394d;
        p0 p0Var = null;
        boolean z5 = true;
        int i11 = 0;
        k1 k1Var = null;
        Map map = null;
        while (z5) {
            int iC = aVarA.C(fVar);
            if (iC == -1) {
                z5 = false;
            } else if (iC == 0) {
                p0Var = (p0) aVarA.x(fVar, 0, n0.f26412a, p0Var);
                i11 |= 1;
            } else if (iC == 1) {
                k1Var = (k1) aVarA.v(fVar, 1, i1.f26385a, k1Var);
                i11 |= 2;
            } else {
                if (iC != 2) {
                    throw new UnknownFieldException(iC);
                }
                map = (Map) aVarA.v(fVar, 2, (a60.a) eVarArr[2].getValue(), map);
                i11 |= 4;
            }
        }
        aVarA.c(fVar);
        return new k0(i11, p0Var, k1Var, map);
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return descriptor;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        k0 value = (k0) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        c60.f fVar = descriptor;
        d60.b bVarA = encoder.a(fVar);
        o40.e[] eVarArr = k0.f26394d;
        n0 n0Var = n0.f26412a;
        p0 p0Var = value.f26395a;
        Map map = value.f26397c;
        k1 k1Var = value.f26396b;
        bVarA.k(fVar, 0, n0Var, p0Var);
        if (bVarA.j(fVar) || k1Var != null) {
            bVarA.e(fVar, 1, i1.f26385a, k1Var);
        }
        if (bVarA.j(fVar) || map != null) {
            bVarA.e(fVar, 2, (a60.a) eVarArr[2].getValue(), map);
        }
        bVarA.c(fVar);
    }

    @Override // e60.a0
    public final a60.a[] typeParametersSerializers() {
        return e60.q0.f17873b;
    }

    static {
        i0 i0Var = new i0();
        f26384a = i0Var;
        e60.s0 s0Var = new e60.s0("com.google.firebase.sessions.SessionData", i0Var, 3);
        s0Var.k(CqsJUZKtUNme.oFDSgQazhQgJx, false);
        s0Var.k("backgroundTime", true);
        s0Var.k("processDataMap", true);
        descriptor = s0Var;
    }
}

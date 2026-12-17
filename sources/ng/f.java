package ng;

import e60.a0;
import e60.f0;
import e60.l0;
import e60.q0;
import e60.r;
import e60.s0;
import ka.s;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f30738a;
    private static final c60.f descriptor;

    static {
        f fVar = new f();
        f30738a = fVar;
        s0 s0Var = new s0("com.google.firebase.sessions.settings.SessionConfigs", fVar, 5);
        s0Var.k("sessionsEnabled", false);
        s0Var.k("sessionSamplingRate", false);
        s0Var.k("sessionTimeoutSeconds", false);
        s0Var.k("cacheDurationSeconds", false);
        s0Var.k("cacheUpdatedTimeSeconds", false);
        descriptor = s0Var;
    }

    @Override // e60.a0
    public final a60.a[] childSerializers() {
        a60.a aVarC = s.c(e60.g.f17823a);
        a60.a aVarC2 = s.c(r.f17876a);
        f0 f0Var = f0.f17820a;
        return new a60.a[]{aVarC, aVarC2, s.c(f0Var), s.c(f0Var), s.c(l0.f17848a)};
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        c60.f fVar = descriptor;
        d60.a aVarA = decoder.a(fVar);
        int i11 = 0;
        Boolean bool = null;
        Double d11 = null;
        Integer num = null;
        Integer num2 = null;
        Long l11 = null;
        boolean z5 = true;
        while (z5) {
            int iC = aVarA.C(fVar);
            if (iC == -1) {
                z5 = false;
            } else if (iC == 0) {
                bool = (Boolean) aVarA.v(fVar, 0, e60.g.f17823a, bool);
                i11 |= 1;
            } else if (iC == 1) {
                d11 = (Double) aVarA.v(fVar, 1, r.f17876a, d11);
                i11 |= 2;
            } else if (iC == 2) {
                num = (Integer) aVarA.v(fVar, 2, f0.f17820a, num);
                i11 |= 4;
            } else if (iC == 3) {
                num2 = (Integer) aVarA.v(fVar, 3, f0.f17820a, num2);
                i11 |= 8;
            } else {
                if (iC != 4) {
                    throw new UnknownFieldException(iC);
                }
                l11 = (Long) aVarA.v(fVar, 4, l0.f17848a, l11);
                i11 |= 16;
            }
        }
        aVarA.c(fVar);
        return new h(i11, bool, d11, num, num2, l11);
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return descriptor;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        h value = (h) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        c60.f fVar = descriptor;
        d60.b bVarA = encoder.a(fVar);
        bVarA.e(fVar, 0, e60.g.f17823a, value.f30739a);
        bVarA.e(fVar, 1, r.f17876a, value.f30740b);
        f0 f0Var = f0.f17820a;
        bVarA.e(fVar, 2, f0Var, value.f30741c);
        bVarA.e(fVar, 3, f0Var, value.f30742d);
        bVarA.e(fVar, 4, l0.f17848a, value.f30743e);
        bVarA.c(fVar);
    }

    @Override // e60.a0
    public final a60.a[] typeParametersSerializers() {
        return q0.f17873b;
    }
}

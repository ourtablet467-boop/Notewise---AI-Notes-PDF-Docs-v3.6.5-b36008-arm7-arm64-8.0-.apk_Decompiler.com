package kg;

import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n0 implements e60.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f26412a;
    private static final c60.f descriptor;

    @Override // e60.a0
    public final a60.a[] childSerializers() {
        e60.d1 d1Var = e60.d1.f17812a;
        return new a60.a[]{d1Var, d1Var, e60.f0.f17820a, e60.l0.f17848a};
    }

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        c60.f fVar = descriptor;
        d60.a aVarA = decoder.a(fVar);
        int i11 = 0;
        int i12 = 0;
        String strR = null;
        String strR2 = null;
        long jD = 0;
        boolean z5 = true;
        while (z5) {
            int iC = aVarA.C(fVar);
            if (iC == -1) {
                z5 = false;
            } else if (iC == 0) {
                strR = aVarA.r(fVar, 0);
                i11 |= 1;
            } else if (iC == 1) {
                strR2 = aVarA.r(fVar, 1);
                i11 |= 2;
            } else if (iC == 2) {
                i12 = aVarA.i(fVar, 2);
                i11 |= 4;
            } else {
                if (iC != 3) {
                    throw new UnknownFieldException(iC);
                }
                jD = aVarA.d(fVar, 3);
                i11 |= 8;
            }
        }
        aVarA.c(fVar);
        return new p0(i11, strR, strR2, i12, jD);
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return descriptor;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        p0 value = (p0) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        c60.f fVar = descriptor;
        d60.b bVarA = encoder.a(fVar);
        bVarA.w(fVar, 0, value.f26417a);
        bVarA.w(fVar, 1, value.f26418b);
        bVarA.B(2, value.f26419c, fVar);
        bVarA.g(fVar, 3, value.f26420d);
        bVarA.c(fVar);
    }

    @Override // e60.a0
    public final a60.a[] typeParametersSerializers() {
        return e60.q0.f17873b;
    }

    static {
        n0 n0Var = new n0();
        f26412a = n0Var;
        e60.s0 s0Var = new e60.s0("com.google.firebase.sessions.SessionDetails", n0Var, 4);
        s0Var.k("sessionId", false);
        s0Var.k("firstSessionId", false);
        s0Var.k(sFYok.YPiFODzWmYyw, false);
        s0Var.k("sessionStartTimestampUs", false);
        descriptor = s0Var;
    }
}

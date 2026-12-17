package kg;

import gt.ZllD.AZrwAcPg;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i1 implements e60.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i1 f26385a;
    private static final c60.f descriptor;

    static {
        i1 i1Var = new i1();
        f26385a = i1Var;
        e60.s0 s0Var = new e60.s0("com.google.firebase.sessions.Time", i1Var, 3);
        s0Var.k("ms", false);
        s0Var.k("us", true);
        s0Var.k("seconds", true);
        descriptor = s0Var;
    }

    @Override // e60.a0
    public final a60.a[] childSerializers() {
        e60.l0 l0Var = e60.l0.f17848a;
        return new a60.a[]{l0Var, l0Var, l0Var};
    }

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        c60.f fVar = descriptor;
        d60.a aVarA = decoder.a(fVar);
        int i11 = 0;
        long jD = 0;
        long jD2 = 0;
        long jD3 = 0;
        boolean z5 = true;
        while (z5) {
            int iC = aVarA.C(fVar);
            if (iC == -1) {
                z5 = false;
            } else if (iC == 0) {
                jD = aVarA.d(fVar, 0);
                i11 |= 1;
            } else if (iC == 1) {
                jD2 = aVarA.d(fVar, 1);
                i11 |= 2;
            } else {
                if (iC != 2) {
                    throw new UnknownFieldException(iC);
                }
                jD3 = aVarA.d(fVar, 2);
                i11 |= 4;
            }
        }
        aVarA.c(fVar);
        return new k1(jD, jD2, i11, jD3);
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return descriptor;
    }

    @Override // e60.a0
    public final a60.a[] typeParametersSerializers() {
        return e60.q0.f17873b;
    }

    @Override // a60.a
    public final void serialize(d60.d dVar, Object obj) {
        k1 value = (k1) obj;
        Intrinsics.checkNotNullParameter(dVar, AZrwAcPg.vaqwN);
        Intrinsics.checkNotNullParameter(value, "value");
        c60.f fVar = descriptor;
        d60.b bVarA = dVar.a(fVar);
        long j11 = value.f26398a;
        long j12 = value.f26400c;
        long j13 = value.f26399b;
        bVarA.g(fVar, 0, j11);
        if (bVarA.j(fVar) || j13 != ((long) 1000) * j11) {
            bVarA.g(fVar, 1, j13);
        }
        if (bVarA.j(fVar) || j12 != j11 / ((long) 1000)) {
            bVarA.g(fVar, 2, j12);
        }
        bVarA.c(fVar);
    }
}

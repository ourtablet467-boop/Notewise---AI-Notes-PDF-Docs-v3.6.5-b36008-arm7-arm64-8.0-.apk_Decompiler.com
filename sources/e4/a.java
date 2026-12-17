package e4;

import j3.a0;
import j3.y;
import j3.z;
import java.math.BigInteger;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f17707a;

    public a(b bVar) {
        this.f17707a = bVar;
    }

    @Override // j3.z
    public final boolean c() {
        return true;
    }

    @Override // j3.z
    public final y e(long j11) {
        b bVar = this.f17707a;
        long j12 = (((long) bVar.f17711e.f17747i) * j11) / 1000000;
        long j13 = bVar.f17709c;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j12);
        long j14 = bVar.f17710d;
        a0 a0Var = new a0(j11, d0.i((bigIntegerValueOf.multiply(BigInteger.valueOf(j14 - j13)).divide(BigInteger.valueOf(bVar.f17713g)).longValue() + j13) - 30000, bVar.f17709c, j14 - 1));
        return new y(a0Var, a0Var);
    }

    @Override // j3.z
    public final long g() {
        b bVar = this.f17707a;
        return (bVar.f17713g * 1000000) / ((long) bVar.f17711e.f17747i);
    }
}

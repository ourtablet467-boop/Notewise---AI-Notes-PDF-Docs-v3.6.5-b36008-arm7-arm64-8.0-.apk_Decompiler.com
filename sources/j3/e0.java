package j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f24594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ bf.b f24595c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(bf.b bVar, z zVar, z zVar2) {
        super(zVar);
        this.f24595c = bVar;
        this.f24594b = zVar2;
    }

    @Override // j3.t, j3.z
    public final y e(long j11) {
        y yVarE = this.f24594b.e(j11);
        a0 a0Var = yVarE.f24680a;
        long j12 = a0Var.f24553a;
        long j13 = a0Var.f24554b;
        long j14 = this.f24595c.f3046c;
        a0 a0Var2 = new a0(j12, j13 + j14);
        a0 a0Var3 = yVarE.f24681b;
        return new y(a0Var2, new a0(a0Var3.f24553a, a0Var3.f24554b + j14));
    }
}

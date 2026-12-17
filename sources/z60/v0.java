package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends s1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f47722h;

    @Override // z60.s1, z60.d
    public final h d(a2 a2Var) {
        a2 a2VarA = a2Var.a();
        float f10 = a2VarA.f47443i;
        float f11 = this.f47722h;
        a2VarA.f47443i = f11;
        double d11 = f11 / f10;
        return new t1(this.f47693e.d(a2VarA), d11, d11);
    }
}

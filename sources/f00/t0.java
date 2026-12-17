package f00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u0 f18887e;

    public t0(String str, u0 u0Var) {
        super(u0Var, str, false);
        tc.b.g(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        tc.b.k(u0Var, "marshaller");
        this.f18887e = u0Var;
    }

    @Override // f00.v0
    public final Object a(byte[] bArr) {
        return this.f18887e.f(new String(bArr, tc.j.f40214a));
    }

    @Override // f00.v0
    public final byte[] b(Object obj) {
        String strA = this.f18887e.a(obj);
        tc.b.k(strA, "null marshaller.toAsciiString()");
        return strA.getBytes(tc.j.f40214a);
    }
}

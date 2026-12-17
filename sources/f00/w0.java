package f00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x0 f18892e;

    public w0(String str, boolean z5, x0 x0Var) {
        super(x0Var, str, z5);
        tc.b.g(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.f18892e = x0Var;
    }

    @Override // f00.v0
    public final Object a(byte[] bArr) {
        return this.f18892e.g(bArr);
    }

    @Override // f00.v0
    public final byte[] b(Object obj) {
        byte[] bArrMo275a = this.f18892e.mo275a(obj);
        tc.b.k(bArrMo275a, "null marshaller.toAsciiString()");
        return bArrMo275a;
    }
}

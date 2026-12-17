package l20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends j20.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f27044d = new byte[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l[] f27045e = new l[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j20.e f27047c;

    public l(byte[] bArr, j20.h hVar) {
        super(j20.g.d(q20.d.f36138b, hVar) + j20.g.b(q20.d.f36137a, bArr));
        this.f27046b = bArr;
        this.f27047c = hVar;
    }

    public static l[] d(b10.e eVar) {
        if (eVar.isEmpty()) {
            return f27045e;
        }
        l[] lVarArr = new l[eVar.size()];
        eVar.forEach(new g(lVarArr, 1));
        return lVarArr;
    }

    @Override // j20.e
    public final void c(j20.k kVar) {
        kVar.w(q20.d.f36137a, this.f27046b);
        kVar.b(q20.d.f36138b, this.f27047c);
    }
}

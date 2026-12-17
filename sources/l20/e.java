package l20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends j20.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27029c;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(int i11, byte[] bArr) {
        int iB;
        this.f27028b = i11;
        switch (i11) {
            case 1:
                if (bArr.length == 0) {
                    iB = 0;
                } else {
                    int i12 = q20.a.f36126a.f24476c;
                    int length = bArr.length;
                    iB = i12 + j20.c.b(length) + length;
                }
                super(iB);
                this.f27029c = bArr;
                break;
            default:
                int i13 = q20.a.f36132g.f24476c;
                int length2 = bArr.length;
                super(j20.c.b(length2) + length2 + i13);
                this.f27029c = bArr;
                break;
        }
    }

    @Override // j20.e
    public final void c(j20.k kVar) {
        switch (this.f27028b) {
            case 0:
                kVar.B(q20.a.f36132g, this.f27029c);
                break;
            default:
                byte[] bArr = this.f27029c;
                if (bArr.length != 0) {
                    kVar.a1(q20.a.f36126a, bArr);
                    break;
                }
                break;
        }
    }
}

package ia;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23271f;

    public u(byte[] bArr, int i11, int i12) {
        super(bArr);
        v.f(i11, i11 + i12, bArr.length);
        this.f23270e = i11;
        this.f23271f = i12;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // ia.v
    public final byte a(int i11) {
        int i12 = this.f23271f;
        if (((i12 - (i11 + 1)) | i11) >= 0) {
            return this.f23274c[this.f23270e + i11];
        }
        if (i11 < 0) {
            throw new ArrayIndexOutOfBoundsException(n2.q.g(i11, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a2.b.e(i11, "Index > length: ", i12, ", "));
    }

    @Override // ia.v
    public final byte b(int i11) {
        return this.f23274c[this.f23270e + i11];
    }

    @Override // ia.v
    public final int c() {
        return this.f23270e;
    }

    @Override // ia.v
    public final int d() {
        return this.f23271f;
    }

    @Override // ia.v
    public final void e(int i11, byte[] bArr) {
        System.arraycopy(this.f23274c, this.f23270e, bArr, 0, i11);
    }
}

package i00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l60.h f22860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22862c;

    public t(l60.h hVar, int i11) {
        this.f22860a = hVar;
        this.f22861b = i11;
    }

    public final void a(byte[] bArr, int i11, int i12) {
        this.f22860a.m277write(bArr, i11, i12);
        this.f22861b -= i12;
        this.f22862c += i12;
    }
}

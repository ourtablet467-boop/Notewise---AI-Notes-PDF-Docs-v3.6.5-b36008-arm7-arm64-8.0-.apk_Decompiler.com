package d4;

import j3.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16399b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16402e;

    public /* synthetic */ a() {
    }

    public String toString() {
        switch (this.f16399b) {
            case 0:
                StringBuilder sb2 = new StringBuilder("AtomSizeTooSmall{type=");
                sb2.append(n2.d0.V(this.f16400c));
                sb2.append(", size=");
                sb2.append(this.f16401d);
                sb2.append(", minHeaderSize=");
                return a2.b.g(this.f16402e, "}", sb2);
            default:
                return super.toString();
        }
    }

    public a(int i11, int i12, long j11) {
        this.f16400c = i11;
        this.f16401d = j11;
        this.f16402e = i12;
    }
}

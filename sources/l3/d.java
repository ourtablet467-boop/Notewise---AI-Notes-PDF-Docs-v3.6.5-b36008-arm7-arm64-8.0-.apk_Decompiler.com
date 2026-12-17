package l3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27074f;

    public d(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f27069a = i11;
        this.f27070b = i12;
        this.f27071c = i13;
        this.f27072d = i14;
        this.f27073e = i15;
        this.f27074f = i16;
    }

    public final int a() {
        int i11 = this.f27069a;
        if (i11 == 1935960438) {
            return 2;
        }
        if (i11 == 1935963489) {
            return 1;
        }
        if (i11 == 1937012852) {
            return 3;
        }
        n2.a.u("Found unsupported streamType fourCC: " + Integer.toHexString(i11));
        return -1;
    }

    @Override // l3.a
    public final int getType() {
        return 1752331379;
    }
}

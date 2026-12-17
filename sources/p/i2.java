package p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f33822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33823h;

    public final void a(int i11, int i12) {
        this.f33818c = i11;
        this.f33819d = i12;
        this.f33823h = true;
        if (this.f33822g) {
            if (i12 != Integer.MIN_VALUE) {
                this.f33816a = i12;
            }
            if (i11 != Integer.MIN_VALUE) {
                this.f33817b = i11;
            }
        } else {
            if (i11 != Integer.MIN_VALUE) {
                this.f33816a = i11;
            }
            if (i12 != Integer.MIN_VALUE) {
                this.f33817b = i12;
            }
        }
    }
}

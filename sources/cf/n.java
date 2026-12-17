package cf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f4237d = new n(null, null, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f4239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4240c;

    public n(n nVar, String str, int i11) {
        this.f4239b = nVar;
        this.f4240c = str;
        this.f4238a = i11;
    }

    public final n a(String str) {
        return new n(this, str, this.f4238a + 1);
    }

    public final String toString() {
        int i11 = this.f4238a;
        if (i11 == 0) {
            return "";
        }
        String str = this.f4240c;
        if (i11 == 1) {
            return str;
        }
        return this.f4239b.toString() + "." + str;
    }
}

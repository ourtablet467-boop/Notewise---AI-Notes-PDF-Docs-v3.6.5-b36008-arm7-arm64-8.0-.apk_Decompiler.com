package g9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20402c;

    public /* synthetic */ a(String str, boolean z5, int i11) {
        this.f20400a = i11;
        this.f20402c = str;
        this.f20401b = z5;
    }

    public boolean a() {
        return this.f20401b;
    }

    public String toString() {
        switch (this.f20400a) {
            case 0:
                String str = this.f20402c;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
                sb2.append("{");
                sb2.append(str);
                sb2.append("}");
                sb2.append(this.f20401b);
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a(boolean z5, String str, int i11) {
        this.f20400a = i11;
        this.f20401b = z5;
        this.f20402c = str;
    }
}

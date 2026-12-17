package o7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f31709b = new k(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f31710c = new k(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f31711d = new k(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f31712e = new k(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31713a;

    public /* synthetic */ k(int i11) {
        this.f31713a = i11;
    }

    public final boolean a(int i11) {
        switch (this.f31713a) {
            case 0:
                return false;
            case 1:
                return (i11 == 3 || i11 == 5) ? false : true;
            case 2:
                return false;
            default:
                return i11 == 2;
        }
    }
}

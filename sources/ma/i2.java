package ma;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f28757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i1 f28758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i1 f28759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i1 f28760d;

    static {
        boolean z5;
        i1 i1Var;
        try {
            Class.forName("java.sql.Date");
            z5 = true;
        } catch (ClassNotFoundException unused) {
            z5 = false;
        }
        f28757a = z5;
        if (z5) {
            f28758b = g2.f28745c;
            f28759c = g2.f28746d;
            i1Var = h2.f28752c;
        } else {
            i1Var = null;
            f28758b = null;
            f28759c = null;
        }
        f28760d = i1Var;
    }
}

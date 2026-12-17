package h6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile z f22134b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f22133a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f22135c = new z();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0 f22136d = new e0(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e0 f22137e = new e0(0);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static z a() {
        z zVar;
        synchronized (f22133a) {
            try {
                if (f22134b == null) {
                    f22134b = new z();
                }
                zVar = f22134b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zVar;
    }

    public static String b(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        if (length >= 20) {
            sb2.append(str.substring(0, 20));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }
}

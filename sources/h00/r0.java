package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends f00.d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f21384a;

    static {
        boolean z5 = false;
        try {
            Class.forName("android.app.Application", false, r0.class.getClassLoader());
            z5 = true;
        } catch (Exception unused) {
        }
        f21384a = z5;
    }
}

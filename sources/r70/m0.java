package r70;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.internal.k0 f37867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f37868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f37869c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f37867a = null;
            f37868b = new a(7);
            f37869c = new a(6);
        } else if (property.equals("Dalvik")) {
            f37867a = new com.google.android.gms.common.api.internal.k0(3);
            f37868b = new n0(0);
            f37869c = new c(6);
        } else {
            f37867a = null;
            f37868b = new n0(1);
            f37869c = new c(6);
        }
    }
}

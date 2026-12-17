package i8;

import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hd.d f23170a = new hd.d(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final hd.d f23171b = new hd.d(2);

    public static void a(String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void c(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void b(Object obj) {
        c(obj, CqsJUZKtUNme.qYzvithpgAN);
    }
}

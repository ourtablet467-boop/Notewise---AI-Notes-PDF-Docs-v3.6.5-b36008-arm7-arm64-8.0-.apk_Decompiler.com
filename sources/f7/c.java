package f7;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f19051a = new b();

    public static void a() {
        f19051a.getClass();
    }

    public static void b(String str) {
        f19051a.getClass();
        HashSet hashSet = b.f19050a;
        if (hashSet.contains(str)) {
            return;
        }
        hashSet.add(str);
    }

    public static void c(String str, Throwable th2) {
        f19051a.getClass();
        HashSet hashSet = b.f19050a;
        if (hashSet.contains(str)) {
            return;
        }
        hashSet.add(str);
    }
}

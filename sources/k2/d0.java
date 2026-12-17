package k2;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f25463a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f25464b = "media3.common";

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void a(String str) {
        try {
            if (f25463a.add(str)) {
                f25464b += ", " + str;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

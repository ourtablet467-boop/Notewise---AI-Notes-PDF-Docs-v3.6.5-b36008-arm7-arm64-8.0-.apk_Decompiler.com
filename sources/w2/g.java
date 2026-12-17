package w2;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements q2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f43778a;

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    static {
        boolean z5;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        f43778a = z5;
    }
}

package oa;

import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class wa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f32437a = true;

    public static void a(ViewGroup viewGroup, boolean z5) {
        if (Build.VERSION.SDK_INT >= 29) {
            w5.e0.b(viewGroup, z5);
            return;
        }
        if (f32437a) {
            try {
                w5.e0.b(viewGroup, z5);
            } catch (NoSuchMethodError unused) {
                f32437a = false;
            }
        }
    }
}

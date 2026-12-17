package oa;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class s9 {
    public static void a(Window window, boolean z5) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 35) {
            h.e.h(window, z5);
        } else {
            if (i11 >= 30) {
                h.e.g(window, z5);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z5 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }
}

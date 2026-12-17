package v0;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import oa.u9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u9 f41918a;

    public w1(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f41918a = new v1(windowInsetsController, new s5.e(windowInsetsController));
        } else {
            this.f41918a = new u1(windowInsetsController, new s5.e(windowInsetsController));
        }
    }

    public w1(Window window, View view) {
        s5.e eVar = new s5.e(view);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 35) {
            this.f41918a = new v1(window, eVar);
        } else if (i11 >= 30) {
            this.f41918a = new u1(window, eVar);
        } else {
            this.f41918a = new t1(window, eVar);
        }
    }
}

package v0;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.p9;
import oa.u9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class u1 extends u9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f41911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s5.e f41912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f41913c;

    public u1(WindowInsetsController windowInsetsController, s5.e eVar) {
        this.f41911a = windowInsetsController;
        this.f41912b = eVar;
    }

    @Override // oa.u9
    public final void a(int i11) {
        if ((i11 & 8) != 0) {
            ((rt.a) this.f41912b.f38932c).S();
        }
        this.f41911a.hide(i11 & (-9));
    }

    @Override // oa.u9
    public boolean b() {
        this.f41911a.setSystemBarsAppearance(0, 0);
        return (this.f41911a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // oa.u9
    public final void c(boolean z5) {
        Window window = this.f41913c;
        if (z5) {
            if (window != null) {
                g(16);
            }
            this.f41911a.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                h(16);
            }
            this.f41911a.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // oa.u9
    public final void d(boolean z5) {
        Window window = this.f41913c;
        if (z5) {
            if (window != null) {
                g(8192);
            }
            this.f41911a.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                h(8192);
            }
            this.f41911a.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // oa.u9
    public void e() {
        Window window = this.f41913c;
        if (window == null) {
            this.f41911a.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        h(ModuleCopy.f10510b);
        g(p9.b.k);
    }

    @Override // oa.u9
    public final void f(int i11) {
        if ((i11 & 8) != 0) {
            ((rt.a) this.f41912b.f38932c).b0();
        }
        this.f41911a.show(i11 & (-9));
    }

    public final void g(int i11) {
        View decorView = this.f41913c.getDecorView();
        decorView.setSystemUiVisibility(i11 | decorView.getSystemUiVisibility());
    }

    public final void h(int i11) {
        View decorView = this.f41913c.getDecorView();
        decorView.setSystemUiVisibility((~i11) & decorView.getSystemUiVisibility());
    }

    public u1(Window window, s5.e eVar) {
        this(window.getInsetsController(), eVar);
        this.f41913c = window;
    }
}

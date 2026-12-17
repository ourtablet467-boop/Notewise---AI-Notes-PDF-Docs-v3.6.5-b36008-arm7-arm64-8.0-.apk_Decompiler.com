package p;

import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e2 extends z1 implements a2 {
    public static final Method E;
    public j.p D;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                E = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // p.a2
    public final void d(o.k kVar, MenuItem menuItem) {
        j.p pVar = this.D;
        if (pVar != null) {
            pVar.d(kVar, menuItem);
        }
    }

    @Override // p.a2
    public final void f(o.k kVar, o.m mVar) {
        j.p pVar = this.D;
        if (pVar != null) {
            pVar.f(kVar, mVar);
        }
    }

    @Override // p.z1
    public final o1 q(Context context, boolean z5) {
        d2 d2Var = new d2(context, z5);
        d2Var.setHoverListener(this);
        return d2Var;
    }
}

package la;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class r6 {
    public static q6 a(int i11) {
        if (i11 != 0) {
            return i11 != 1 ? new dc.m() : new dc.e();
        }
        return new dc.m();
    }

    public static void b(ViewGroup viewGroup, float f10) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof dc.j) {
            ((dc.j) background).p(f10);
        }
    }

    public static void c(View view, dc.j jVar) {
        qb.a aVar = jVar.f16770c.f16753c;
        if (aVar != null && aVar.f36687a) {
            float elevation = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                elevation += ((View) parent).getElevation();
            }
            dc.h hVar = jVar.f16770c;
            if (hVar.f16762m != elevation) {
                hVar.f16762m = elevation;
                jVar.B();
            }
        }
    }

    public static void d(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof dc.j) {
            c(viewGroup, (dc.j) background);
        }
    }
}

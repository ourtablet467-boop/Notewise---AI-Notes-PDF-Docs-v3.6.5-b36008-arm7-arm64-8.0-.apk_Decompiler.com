package eu;

import android.graphics.Path;
import android.graphics.RectF;
import android.util.Pair;
import cy.c7;
import cy.y6;
import java.util.Collections;
import uc.f1;
import uc.l1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface k {
    f1 a();

    boolean b(float f10, float f11, float f12, float f13);

    RectF c();

    k copy();

    boolean e(float f10, float f11);

    f1 f();

    Path g();

    c7 h();

    boolean isEmpty();

    j j(String str);

    f1 k();

    Pair l(float f10, y6 y6Var);

    l1 m();

    default c7.c n() {
        return new c7.c(Collections.EMPTY_MAP);
    }

    boolean o(String str, float f10, float f11);

    b0 p(y6 y6Var, float f10, boolean z5);
}

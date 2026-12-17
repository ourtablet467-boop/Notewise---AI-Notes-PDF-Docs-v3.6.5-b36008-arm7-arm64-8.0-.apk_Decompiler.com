package w5;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends k0 {
    @Override // oa.xa
    public final float a(View view) {
        return view.getTransitionAlpha();
    }

    @Override // oa.xa
    public final void b(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // w5.k0, oa.xa
    public final void c(View view, int i11) {
        view.setTransitionVisibility(i11);
    }

    @Override // w5.k0
    public final void d(View view, int i11, int i12, int i13, int i14) {
        view.setLeftTopRightBottom(i11, i12, i13, i14);
    }

    @Override // w5.k0
    public final void e(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // w5.k0
    public final void f(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}

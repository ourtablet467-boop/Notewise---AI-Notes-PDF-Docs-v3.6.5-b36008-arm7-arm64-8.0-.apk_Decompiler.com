package w5;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import oa.xa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class k0 extends xa {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f43882d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f43883e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f43884f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f43885g = true;

    @Override // oa.xa
    public void c(View view, int i11) {
        if (Build.VERSION.SDK_INT == 28) {
            super.c(view, i11);
            return;
        }
        if (f43885g) {
            try {
                j0.a(view, i11);
            } catch (NoSuchMethodError unused) {
                f43885g = false;
            }
        }
    }

    public void d(View view, int i11, int i12, int i13, int i14) {
        if (f43884f) {
            try {
                i0.a(view, i11, i12, i13, i14);
            } catch (NoSuchMethodError unused) {
                f43884f = false;
            }
        }
    }

    public void e(View view, Matrix matrix) {
        if (f43882d) {
            try {
                h0.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f43882d = false;
            }
        }
    }

    public void f(View view, Matrix matrix) {
        if (f43883e) {
            try {
                h0.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f43883e = false;
            }
        }
    }
}

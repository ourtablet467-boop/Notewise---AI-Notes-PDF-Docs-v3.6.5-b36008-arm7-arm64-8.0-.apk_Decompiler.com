package oa;

import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class xa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f32464a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f32465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f32466c;

    public float a(View view) {
        if (f32464a) {
            try {
                return w5.g0.a(view);
            } catch (NoSuchMethodError unused) {
                f32464a = false;
            }
        }
        return view.getAlpha();
    }

    public void b(View view, float f10) {
        if (f32464a) {
            try {
                w5.g0.b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f32464a = false;
            }
        }
        view.setAlpha(f10);
    }

    public void c(View view, int i11) {
        if (!f32466c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f32465b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f32466c = true;
        }
        Field field = f32465b;
        if (field != null) {
            try {
                f32465b.setInt(view, i11 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }
}

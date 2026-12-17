package oa;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class vb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f32407a = true;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Drawable a(Context context, Context context2, int i11, Resources.Theme theme) {
        try {
            if (f32407a) {
                return b(context2, i11, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e10) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e10;
            }
            return context2.getDrawable(i11);
        } catch (NoClassDefFoundError unused2) {
            f32407a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = l0.k.f26881a;
        return resources.getDrawable(i11, theme);
    }

    public static Drawable b(Context context, int i11, Resources.Theme theme) {
        Context context2 = context;
        if (theme != null) {
            n.c cVar = new n.c(context2);
            cVar.f29524b = theme;
            cVar.a(theme.getResources().getConfiguration());
            context2 = cVar;
        }
        return na.n0.a(context2, i11);
    }
}

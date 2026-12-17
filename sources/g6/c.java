package g6;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b, f, h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f20277c = new c(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f20278d = new c(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f20279e = new c(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f20280f = new c(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f20281g = new c(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f20282h = new c(5);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f20283i = new c(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20284b;

    public /* synthetic */ c(int i11) {
        this.f20284b = i11;
    }

    @Override // g6.f
    public float a(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g6.h
    public f6.a b(Activity activity, f densityCompatHelper) {
        switch (this.f20284b) {
            case 4:
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
                b.f20276a.getClass();
                break;
            case 5:
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
                b.f20276a.getClass();
                break;
            default:
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
                b.f20276a.getClass();
                break;
        }
        return new f6.a(new e6.a(a.a().c(activity)), densityCompatHelper.a(activity));
    }

    @Override // g6.b
    public Rect c(Activity activity) throws Exception {
        int i11 = this.f20284b;
        a aVar = b.f20276a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        switch (i11) {
            case 0:
                Rect rect = new Rect();
                Display display = activity.getWindowManager().getDefaultDisplay();
                display.getRectSize(rect);
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (!activity.isInMultiWindowMode()) {
                    Intrinsics.checkNotNull(display);
                    Intrinsics.checkNotNullParameter(display, "display");
                    Point point = new Point();
                    display.getRealSize(point);
                    Resources resources = activity.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    int i12 = rect.bottom + dimensionPixelSize;
                    if (i12 == point.y) {
                        rect.bottom = i12;
                    } else {
                        int i13 = rect.right + dimensionPixelSize;
                        if (i13 == point.x) {
                            rect.right = i13;
                        }
                    }
                }
                return rect;
            case 1:
                Rect rect2 = new Rect();
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity.isInMultiWindowMode()) {
                        Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                        rect2.set((Rect) objInvoke);
                    } else {
                        Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                        Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                        rect2.set((Rect) objInvoke2);
                    }
                    break;
                } catch (Exception e10) {
                    if (!(e10 instanceof NoSuchFieldException) && !(e10 instanceof NoSuchMethodException) && !(e10 instanceof IllegalAccessException) && !(e10 instanceof InvocationTargetException)) {
                        throw e10;
                    }
                    aVar.getClass();
                    a aVar2 = a.f20275a;
                    activity.getWindowManager().getDefaultDisplay().getRectSize(rect2);
                }
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (!activity.isInMultiWindowMode()) {
                    Resources resources2 = activity.getResources();
                    int identifier2 = resources2.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize2 = identifier2 > 0 ? resources2.getDimensionPixelSize(identifier2) : 0;
                    int i14 = rect2.bottom + dimensionPixelSize2;
                    if (i14 == point2.y) {
                        rect2.bottom = i14;
                    } else {
                        int i15 = rect2.right + dimensionPixelSize2;
                        if (i15 == point2.x) {
                            rect2.right = i15;
                        } else if (rect2.left == dimensionPixelSize2) {
                            rect2.left = 0;
                        }
                    }
                }
                if (rect2.width() < point2.x || rect2.height() < point2.y) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (!activity.isInMultiWindowMode()) {
                        Intrinsics.checkNotNull(defaultDisplay);
                        DisplayCutout displayCutoutA = e.a(defaultDisplay);
                        if (displayCutoutA != null) {
                            if (rect2.left == e.q(displayCutoutA)) {
                                rect2.left = 0;
                            }
                            if (point2.x - rect2.right == e.r(displayCutoutA)) {
                                rect2.right = e.r(displayCutoutA) + rect2.right;
                            }
                            if (rect2.top == e.s(displayCutoutA)) {
                                rect2.top = 0;
                            }
                            if (point2.y - rect2.bottom == e.p(displayCutoutA)) {
                                rect2.bottom = e.p(displayCutoutA) + rect2.bottom;
                            }
                        }
                    }
                }
                return rect2;
            default:
                Configuration configuration2 = activity.getResources().getConfiguration();
                try {
                    Field declaredField2 = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(configuration2);
                    Object objInvoke3 = obj2.getClass().getDeclaredMethod("getBounds", null).invoke(obj2, null);
                    Intrinsics.checkNotNull(objInvoke3, "null cannot be cast to non-null type android.graphics.Rect");
                    return new Rect((Rect) objInvoke3);
                } catch (Exception e11) {
                    if (!(e11 instanceof NoSuchFieldException) && !(e11 instanceof NoSuchMethodException) && !(e11 instanceof IllegalAccessException) && !(e11 instanceof InvocationTargetException)) {
                        throw e11;
                    }
                    aVar.getClass();
                    a aVar3 = a.f20275a;
                    return f20278d.c(activity);
                }
        }
    }
}

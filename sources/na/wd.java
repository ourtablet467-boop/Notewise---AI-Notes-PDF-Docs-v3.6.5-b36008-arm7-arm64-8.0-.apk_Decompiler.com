package na;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class wd {
    public static cy.u a(int i11) {
        int iRgb = Color.rgb(Color.red(i11), Color.green(i11), Color.blue(i11));
        cy.t tVarQ = cy.u.q();
        tVarQ.j(b(iRgb));
        tVarQ.l(Color.alpha(i11) / 255.0f);
        return (cy.u) tVarQ.m19build();
    }

    public static String b(int i11) {
        return String.format("#%06X", Integer.valueOf(i11 & 16777215));
    }

    public static String c(cy.u uVar) {
        return String.format("#%06X", Integer.valueOf(n(uVar.o(), 1.0f) & 16777215));
    }

    public static cy.u d(String str) {
        cy.t tVarQ = cy.u.q();
        tVarQ.j(str);
        tVarQ.l(1.0f);
        return (cy.u) tVarQ.m19build();
    }

    public static float e(Context context, float f10) {
        return f10 * context.getResources().getDisplayMetrics().density;
    }

    public static Activity f(View view) {
        Context context = view.getContext();
        while (true) {
            Context context2 = context;
            if (!(context2 instanceof ContextWrapper)) {
                return null;
            }
            if (context2 instanceof Activity) {
                return (Activity) context2;
            }
            context = ((ContextWrapper) context2).getBaseContext();
        }
    }

    public static int g(int i11) {
        float[] fArr = new float[3];
        Color.colorToHSV(i11, fArr);
        fArr[1] = Math.min(1.0f, 0.33333334f * fArr[1]);
        return Color.HSVToColor(Color.alpha(i11), fArr);
    }

    public static String h(Context context, int i11) {
        if (i11 == context.getColor(R.color.folder_color_red)) {
            return context.getString(R.string.color_red);
        }
        if (i11 == context.getColor(R.color.folder_color_blue)) {
            return context.getString(R.string.color_blue);
        }
        if (i11 == context.getColor(R.color.folder_color_green)) {
            return context.getString(R.string.color_green);
        }
        if (i11 == context.getColor(R.color.folder_color_yellow)) {
            return context.getString(R.string.color_yellow);
        }
        if (i11 == context.getColor(R.color.folder_color_orange)) {
            return context.getString(R.string.color_orange);
        }
        if (i11 == context.getColor(R.color.folder_color_purple)) {
            return context.getString(R.string.color_purple);
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static int i(cy.y6 y6Var) {
        switch (y6Var) {
            case LINE_TYPE_UNKNOWN:
            case LINE_TYPE_SOLID:
            case UNRECOGNIZED:
                return R.drawable.ic_line_solid;
            case LINE_TYPE_DOT:
                return R.drawable.ic_line_dot;
            case f16271f:
                return R.drawable.ic_line_dash_dense;
            case LINE_TYPE_SPARSE_DASH:
                return R.drawable.ic_line_dash_sparse;
            case LINE_TYPE_DOT_DASH:
                return R.drawable.ic_line_dot_dash;
            case LINE_TYPE_SHORT_LONG_DASH:
                return R.drawable.ic_line_short_long_dash;
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int j(cy.h9 h9Var) {
        int iOrdinal = h9Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return R.drawable.ic_draw_straight_line;
            }
            if (iOrdinal == 2) {
                return R.drawable.ic_draw_non_straight_line;
            }
            if (iOrdinal != 3 && iOrdinal != 4) {
                throw new IncompatibleClassChangeError();
            }
        }
        return R.drawable.ic_hold_to_draw_straight_line;
    }

    public static View k(s1.c0 c0Var) {
        s1.u uVar;
        Dialog dialog;
        Dialog dialog2;
        s1.c0 c0Var2 = c0Var.f38616y;
        if (c0Var2 == null) {
            return null;
        }
        if (!(c0Var2 instanceof hb.g) || (dialog2 = ((hb.g) c0Var2).J0) == null) {
            return (!(c0Var2 instanceof s1.u) || (dialog = (uVar = (s1.u) c0Var2).J0) == null || dialog.getWindow() == null) ? c0Var2.I : uVar.J0.getWindow().getDecorView();
        }
        return dialog2.findViewById(R.id.design_bottom_sheet);
    }

    public static Rect l(Activity activity, View view) {
        if (activity != null && view.isAttachedToWindow()) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int[] iArr2 = new int[2];
            Window window = activity.getWindow();
            if (window != null) {
                window.getDecorView().getLocationOnScreen(iArr2);
                int i11 = iArr[0] - iArr2[0];
                int i12 = iArr[1] - iArr2[1];
                return new Rect(i11, i12, view.getWidth() + i11, view.getHeight() + i12);
            }
        }
        return null;
    }

    public static int m(String str) {
        String strConcat = str;
        try {
            if (strConcat.charAt(0) != '#') {
                strConcat = "#".concat(strConcat);
            }
            return Color.parseColor(strConcat);
        } catch (Throwable unused) {
            return -16777216;
        }
    }

    public static int n(String str, float f10) {
        int iM = m(str);
        return Color.argb((int) ((f10 * 255.0f) + 0.5f), Color.red(iM), Color.green(iM), Color.blue(iM));
    }

    public static cy.u o(String str) {
        int iM = m(str);
        int iRgb = Color.rgb(Color.red(iM), Color.green(iM), Color.blue(iM));
        cy.t tVarQ = cy.u.q();
        tVarQ.j(b(iRgb));
        tVarQ.l(Color.alpha(iM) / 255.0f);
        return (cy.u) tVarQ.m19build();
    }

    public static void p(Context context, View view) {
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static int q(cy.w wVar) {
        return Color.HSVToColor(new float[]{wVar.p(), wVar.q(), wVar.r()});
    }

    public static cy.w r(int i11) {
        float[] fArr = new float[3];
        Color.colorToHSV(i11, fArr);
        cy.v vVarS = cy.w.s();
        vVarS.j(fArr[0]);
        vVarS.l(fArr[1]);
        vVarS.m(fArr[2]);
        return (cy.w) vVarS.m19build();
    }

    public static boolean s(String str) {
        String strConcat = str;
        if (strConcat == null || strConcat.isEmpty()) {
            return false;
        }
        if (strConcat.charAt(0) != '#') {
            strConcat = "#".concat(strConcat);
        }
        try {
            Color.parseColor(strConcat);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean t(s1.f0 f0Var, View view) {
        if (view == null || !view.isShown() || view.getVisibility() != 0) {
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        Size sizeA = zd.a(f0Var);
        return rect.intersect(new Rect(0, 0, sizeA.getWidth(), sizeA.getHeight()));
    }

    public static Bitmap u(View view, Path path, RectF rectF) {
        int i11;
        int i12;
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (rectF != null) {
            float f10 = rectF.left;
            int i13 = (int) f10;
            float f11 = rectF.top;
            i12 = (int) f11;
            width = (int) (rectF.right - f10);
            int i14 = (int) (rectF.bottom - f11);
            if (i13 < 0 || i12 < 0 || width <= 0 || i14 <= 0) {
                return null;
            }
            height = i14;
            i11 = i13;
        } else {
            i11 = 0;
            i12 = 0;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (path != null) {
                Path path2 = new Path(path);
                path2.offset(-i11, -i12);
                canvas.clipPath(path2);
            }
            if (i11 != 0 || i12 != 0) {
                canvas.translate(-i11, -i12);
            }
            view.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int v(cy.u uVar) {
        return n(uVar.o(), uVar.p());
    }
}

package o;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f31235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f31238e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f31241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f31242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PopupWindow.OnDismissListener f31243j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31239f = 8388611;
    public final t k = new t(this);

    public u(Context context, k kVar, View view, boolean z5, int i11, int i12) {
        this.f31234a = context;
        this.f31235b = kVar;
        this.f31238e = view;
        this.f31236c = z5;
        this.f31237d = i11;
    }

    public final s a() {
        s b0Var;
        if (this.f31242i == null) {
            Context context = this.f31234a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                b0Var = new e(context, this.f31238e, this.f31237d, this.f31236c);
            } else {
                b0Var = new b0(this.f31234a, this.f31235b, this.f31238e, this.f31237d, this.f31236c);
            }
            b0Var.n(this.f31235b);
            b0Var.t(this.k);
            b0Var.p(this.f31238e);
            b0Var.k(this.f31241h);
            b0Var.q(this.f31240g);
            b0Var.r(this.f31239f);
            this.f31242i = b0Var;
        }
        return this.f31242i;
    }

    public final boolean b() {
        s sVar = this.f31242i;
        return sVar != null && sVar.a();
    }

    public void c() {
        this.f31242i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f31243j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i11, int i12, boolean z5, boolean z11) {
        s sVarA = a();
        sVarA.u(z11);
        if (z5) {
            if ((Gravity.getAbsoluteGravity(this.f31239f, this.f31238e.getLayoutDirection()) & 7) == 5) {
                i11 -= this.f31238e.getWidth();
            }
            sVarA.s(i11);
            sVarA.v(i12);
            int i13 = (int) ((this.f31234a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            sVarA.f31232b = new Rect(i11 - i13, i12 - i13, i11 + i13, i12 + i13);
        }
        sVarA.g();
    }
}

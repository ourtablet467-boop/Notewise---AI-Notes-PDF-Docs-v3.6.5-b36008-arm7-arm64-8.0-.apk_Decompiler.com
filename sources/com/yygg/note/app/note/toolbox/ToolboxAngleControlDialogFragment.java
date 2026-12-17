package com.yygg.note.app.note.toolbox;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.lifecycle.i1;
import androidx.lifecycle.l1;
import b10.b;
import com.google.android.gms.internal.mlkit_vision_digital_ink.lw;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import com.yygg.note.app.R;
import com.yygg.note.app.note.toolbox.tooldetails.view.PropertySliderView;
import f2.c;
import ja.i;
import ko.b0;
import kotlin.jvm.internal.Intrinsics;
import la.q8;
import n2.q;
import oa.hd;
import s.f;
import s1.f0;
import uv.t;
import uv.u;
import xq.t1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class ToolboxAngleControlDialogFragment extends aw.a {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final Range f15208a1 = new Range(0, 359);
    public i U0;
    public int V0;
    public AngleType W0;
    public lw X0;
    public t1 Y0;
    public t Z0;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public enum AngleType {
        RULER
    }

    public ToolboxAngleControlDialogFragment() {
        super(4);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // s1.u, s1.c0
    public final void K(Bundle bundle) {
        super.K(bundle);
        f0 f0VarA0 = a0();
        l1 l1VarD = q.d(f0VarA0, "owner", f0VarA0, "owner");
        i1 factory = f0VarA0.getDefaultViewModelProviderFactory();
        c defaultCreationExtras = q.e(f0VarA0, "owner", l1VarD, ProductResponseJsonKeys.STORE);
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
        b0 b0VarR = q.r(l1VarD, factory, defaultCreationExtras, t.class, "modelClass");
        i50.c cVarN = f.n(t.class, "<this>", t.class, "modelClass", "modelClass");
        String strA = q8.a(cVarN);
        if (strA == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.Z0 = (t) b0VarR.n(cVarN, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA));
        f0 f0VarA1 = a0();
        l1 l1VarD2 = q.d(f0VarA1, "owner", f0VarA1, "owner");
        i1 factory2 = f0VarA1.getDefaultViewModelProviderFactory();
        c defaultCreationExtras2 = q.e(f0VarA1, "owner", l1VarD2, ProductResponseJsonKeys.STORE);
        Intrinsics.checkNotNullParameter(factory2, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras2, "defaultCreationExtras");
        b0 b0VarR2 = q.r(l1VarD2, factory2, defaultCreationExtras2, t1.class, "modelClass");
        i50.c cVarN2 = f.n(t1.class, "<this>", t1.class, "modelClass", "modelClass");
        String strA2 = q8.a(cVarN2);
        if (strA2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.Y0 = (t1) b0VarR2.n(cVarN2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA2));
        this.V0 = a.a(b0()).b();
        this.W0 = a.a(b0()).c();
    }

    @Override // s1.u, s1.c0
    public final void U() {
        super.U();
        i.B(this.J0, a0(), null);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s1.u
    public final Dialog q0(Bundle bundle) {
        View viewInflate = t().inflate(R.layout.fragment_toolbox_angle_control_dialog, (ViewGroup) null, false);
        PropertySliderView propertySliderView = (PropertySliderView) hd.a(viewInflate, R.id.angle_control_slider);
        if (propertySliderView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.angle_control_slider)));
        }
        this.X0 = new lw(24, (LinearLayout) viewInflate, propertySliderView);
        Dialog dialog = new Dialog(c0());
        dialog.requestWindowFeature(1);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView((LinearLayout) this.X0.f7618c);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getDecorView().setBackgroundResource(R.drawable.dialog_background);
            window.clearFlags(2);
            window.getAttributes().gravity = 51;
        }
        this.U0.w(a0(), this, dialog, this.V0, w().getDimensionPixelSize(R.dimen.sketch_toolbox_control_dialog_width_general), this.Y0.p0());
        if (this.W0 == AngleType.RULER) {
            PropertySliderView propertySliderView2 = (PropertySliderView) this.X0.f7619d;
            Range range = f15208a1;
            propertySliderView2.d(((Integer) range.getLower()).intValue(), ((Integer) range.getUpper()).intValue());
            ((PropertySliderView) this.X0.f7619d).setLabelFormatter(new u(0));
            ((PropertySliderView) this.X0.f7619d).setOnSliderChangeListener(new b(this, 22));
            this.Z0.f41661b.e(this, new ur.c(this, 2));
        }
        return dialog;
    }
}

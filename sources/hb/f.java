package hb;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.datepicker.j;
import com.google.android.material.datepicker.l;
import com.yygg.note.app.R;
import j.z;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k9.i;
import ko.p;
import kotlin.jvm.internal.IntCompanionObject;
import oa.s9;
import v0.h0;
import v0.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BottomSheetBehavior f22181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f22182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CoordinatorLayout f22183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f22184j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22185l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22186m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e f22187n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f22188o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p f22189p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f22190q;

    public f(Context context) {
        this(context, 0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        this.f22188o = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        f();
        super.cancel();
    }

    public final void e() {
        if (this.f22182h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f22182h = frameLayout;
            this.f22183i = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f22182h.findViewById(R.id.design_bottom_sheet);
            this.f22184j = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorB = BottomSheetBehavior.B(frameLayout2);
            this.f22181g = bottomSheetBehaviorB;
            ArrayList arrayList = bottomSheetBehaviorB.f8815x0;
            d dVar = this.f22190q;
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
            }
            this.f22181g.H(this.k);
            this.f22189p = new p(this.f22181g, this.f22184j);
        }
    }

    public final BottomSheetBehavior f() {
        if (this.f22181g == null) {
            e();
        }
        return this.f22181g;
    }

    public final FrameLayout g(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f22182h.findViewById(R.id.coordinator);
        if (i11 != 0 && view == null) {
            view = getLayoutInflater().inflate(i11, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f22188o) {
            FrameLayout frameLayout = this.f22182h;
            i iVar = new i(this, 26);
            WeakHashMap weakHashMap = q0.f41885a;
            h0.k(frameLayout, iVar);
        }
        this.f22184j.removeAllViews();
        if (layoutParams == null) {
            this.f22184j.addView(view);
        } else {
            this.f22184j.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new l(this, 1));
        q0.m(this.f22184j, new j(this, 3));
        this.f22184j.setOnTouchListener(new gc.f(1));
        return this.f22182h;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z5 = this.f22188o && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f22182h;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z5);
            }
            CoordinatorLayout coordinatorLayout = this.f22183i;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z5);
            }
            s9.a(window, !z5);
            e eVar = this.f22187n;
            if (eVar != null) {
                eVar.e(window);
            }
        }
        p pVar = this.f22189p;
        if (pVar == null) {
            return;
        }
        if (!this.k) {
            pVar.m();
            return;
        }
        wb.c cVar = (wb.c) pVar.f26614c;
        if (cVar != null) {
            cVar.b((wb.b) pVar.f26615d, (View) pVar.f26616e, false);
        }
    }

    @Override // j.z, e.r, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(IntCompanionObject.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        e eVar = this.f22187n;
        if (eVar != null) {
            eVar.e(null);
        }
        p pVar = this.f22189p;
        if (pVar != null) {
            pVar.m();
        }
    }

    @Override // e.r, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f22181g;
        if (bottomSheetBehavior != null && bottomSheetBehavior.f8794m0 == 5) {
            bottomSheetBehavior.J(4);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z5) {
        super.setCancelable(z5);
        if (this.k != z5) {
            this.k = z5;
            BottomSheetBehavior bottomSheetBehavior = this.f22181g;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.H(z5);
            }
            if (getWindow() != null) {
                p pVar = this.f22189p;
                if (pVar == null) {
                    return;
                }
                if (this.k) {
                    wb.c cVar = (wb.c) pVar.f26614c;
                    if (cVar != null) {
                        cVar.b((wb.b) pVar.f26615d, (View) pVar.f26616e, false);
                    }
                } else {
                    pVar.m();
                }
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z5) {
        super.setCanceledOnTouchOutside(z5);
        if (z5 && !this.k) {
            this.k = true;
        }
        this.f22185l = z5;
        this.f22186m = true;
    }

    @Override // j.z, e.r, android.app.Dialog
    public final void setContentView(int i11) {
        super.setContentView(g(null, i11, null));
    }

    @Override // j.z, e.r, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(g(view, 0, null));
    }

    @Override // j.z, e.r, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(g(view, 0, layoutParams));
    }

    public f(Context context, int i11) {
        if (i11 == 0) {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true)) {
                i11 = typedValue.resourceId;
            } else {
                i11 = R.style.Theme_Design_Light_BottomSheetDialog;
            }
        }
        super(context, i11);
        this.k = true;
        this.f22185l = true;
        this.f22190q = new d(this);
        c().i(1);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        this.f22188o = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}

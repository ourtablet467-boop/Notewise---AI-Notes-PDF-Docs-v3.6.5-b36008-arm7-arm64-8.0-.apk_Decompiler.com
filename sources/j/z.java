package j;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yygg.note.app.R;
import oa.q9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class z extends e.r implements i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x f24378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f24379f;

    /* JADX WARN: Type inference failed for: r2v2, types: [j.y] */
    public z(Context context, int i11) {
        int i12;
        if (i11 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i12 = typedValue.resourceId;
        } else {
            i12 = i11;
        }
        super(context, i12);
        this.f24379f = new v0.l() { // from class: j.y
            @Override // v0.l
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f24377b.d(keyEvent);
            }
        };
        m mVarC = c();
        if (i11 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i11 = typedValue2.resourceId;
        }
        ((x) mVarC).f24364t0 = i11;
        mVarC.e();
    }

    @Override // e.r, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        x xVar = (x) c();
        xVar.z();
        ((ViewGroup) xVar.C.findViewById(android.R.id.content)).addView(view, layoutParams);
        xVar.f24352n.a(xVar.f24350m.getCallback());
    }

    public final m c() {
        if (this.f24378e == null) {
            l lVar = m.f24309b;
            this.f24378e = new x(getContext(), getWindow(), this, this);
        }
        return this.f24378e;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        c().f();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return q9.b(this.f24379f, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i11) {
        x xVar = (x) c();
        xVar.z();
        return xVar.f24350m.findViewById(i11);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        x xVar = (x) c();
        if (xVar.f24356p != null) {
            xVar.D();
            xVar.f24356p.getClass();
            xVar.E(0);
        }
    }

    @Override // e.r, android.app.Dialog
    public void onCreate(Bundle bundle) {
        x xVar = (x) c();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(xVar.f24348l);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(xVar);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        super.onCreate(bundle);
        c().e();
    }

    @Override // e.r, android.app.Dialog
    public final void onStop() {
        super.onStop();
        x xVar = (x) c();
        xVar.D();
        h0 h0Var = xVar.f24356p;
        if (h0Var != null) {
            h0Var.f24299t = false;
            kh.e eVar = h0Var.f24298s;
            if (eVar != null) {
                eVar.a();
            }
        }
    }

    @Override // e.r, android.app.Dialog
    public void setContentView(int i11) {
        b();
        c().j(i11);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().o(charSequence);
    }

    @Override // e.r, android.app.Dialog
    public void setContentView(View view) {
        b();
        c().k(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i11) {
        super.setTitle(i11);
        c().o(getContext().getString(i11));
    }

    @Override // e.r, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        c().l(view, layoutParams);
    }
}

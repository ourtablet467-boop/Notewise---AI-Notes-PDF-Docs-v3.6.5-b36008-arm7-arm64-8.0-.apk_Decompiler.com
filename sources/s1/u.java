package s1;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.yygg.note.app.R;
import kotlin.jvm.internal.Intrinsics;
import na.ah;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class u extends c0 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public boolean H0;
    public Dialog J0;
    public boolean K0;
    public boolean L0;
    public boolean M0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public Handler f38773y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final jc.x f38774z0 = new jc.x(this, 9);
    public final q A0 = new q(this);
    public final r B0 = new r(this);
    public int C0 = 0;
    public int D0 = 0;
    public boolean E0 = true;
    public boolean F0 = true;
    public int G0 = -1;
    public final s I0 = new s(this, 0);
    public boolean N0 = false;

    @Override // s1.c0
    public final void G() {
        this.G = true;
    }

    @Override // s1.c0
    public void J(Context context) {
        super.J(context);
        this.f38604r0.f(this.I0);
        if (!this.M0) {
            this.L0 = false;
        }
    }

    @Override // s1.c0
    public void K(Bundle bundle) {
        super.K(bundle);
        this.f38773y0 = new Handler();
        this.F0 = this.A == 0;
        if (bundle != null) {
            this.C0 = bundle.getInt("android:style", 0);
            this.D0 = bundle.getInt("android:theme", 0);
            this.E0 = bundle.getBoolean("android:cancelable", true);
            this.F0 = bundle.getBoolean("android:showsDialog", this.F0);
            this.G0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // s1.c0
    public final void N() {
        this.G = true;
        Dialog dialog = this.J0;
        if (dialog != null) {
            this.K0 = true;
            dialog.setOnDismissListener(null);
            this.J0.dismiss();
            if (!this.L0) {
                onDismiss(this.J0);
            }
            this.J0 = null;
            this.N0 = false;
        }
    }

    @Override // s1.c0
    public final void O() {
        this.G = true;
        if (!this.M0 && !this.L0) {
            this.L0 = true;
        }
        this.f38604r0.j(this.I0);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s1.c0
    public LayoutInflater P(Bundle bundle) {
        LayoutInflater layoutInflaterP = super.P(bundle);
        boolean z5 = this.F0;
        if (z5 && !this.H0) {
            if (z5 && !this.N0) {
                try {
                    this.H0 = true;
                    Dialog dialogQ0 = q0(bundle);
                    this.J0 = dialogQ0;
                    if (this.F0) {
                        t0(dialogQ0, this.C0);
                        Context contextS = s();
                        if (contextS instanceof Activity) {
                            this.J0.setOwnerActivity((Activity) contextS);
                        }
                        this.J0.setCancelable(this.E0);
                        this.J0.setOnCancelListener(this.A0);
                        this.J0.setOnDismissListener(this.B0);
                        this.N0 = true;
                    } else {
                        this.J0 = null;
                    }
                    this.H0 = false;
                } catch (Throwable th2) {
                    this.H0 = false;
                    throw th2;
                }
            }
            if (w0.K(2)) {
                toString();
            }
            Dialog dialog = this.J0;
            if (dialog != null) {
                return layoutInflaterP.cloneInContext(dialog.getContext());
            }
        } else if (w0.K(2)) {
            toString();
        }
        return layoutInflaterP;
    }

    @Override // s1.c0
    public void T(Bundle bundle) {
        Dialog dialog = this.J0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i11 = this.C0;
        if (i11 != 0) {
            bundle.putInt("android:style", i11);
        }
        int i12 = this.D0;
        if (i12 != 0) {
            bundle.putInt("android:theme", i12);
        }
        boolean z5 = this.E0;
        if (!z5) {
            bundle.putBoolean("android:cancelable", z5);
        }
        boolean z11 = this.F0;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i13 = this.G0;
        if (i13 != -1) {
            bundle.putInt("android:backStackId", i13);
        }
    }

    @Override // s1.c0
    public void U() {
        this.G = true;
        Dialog dialog = this.J0;
        if (dialog != null) {
            this.K0 = false;
            dialog.show();
            View decorView = this.J0.getWindow().getDecorView();
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            Intrinsics.checkNotNullParameter(decorView, "<this>");
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // s1.c0
    public void V() {
        this.G = true;
        Dialog dialog = this.J0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // s1.c0
    public final void X(Bundle bundle) {
        Bundle bundle2;
        this.G = true;
        if (this.J0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.J0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // s1.c0
    public final void Y(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.Y(layoutInflater, viewGroup, bundle);
        if (this.I == null && this.J0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.J0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // s1.c0
    public final ah n() {
        return new t(this, new x(this));
    }

    public void o0() {
        p0(false, false, false);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.K0) {
            if (w0.K(3)) {
                toString();
            }
            p0(true, true, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void p0(boolean z5, boolean z11, boolean z12) {
        if (this.L0) {
            return;
        }
        this.L0 = true;
        this.M0 = false;
        Dialog dialog = this.J0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.J0.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.f38773y0.getLooper()) {
                    onDismiss(this.J0);
                } else {
                    this.f38773y0.post(this.f38774z0);
                }
            }
        }
        this.K0 = true;
        if (this.G0 < 0) {
            a aVar = new a(v());
            aVar.f38560r = true;
            aVar.k(this);
            if (z12) {
                aVar.g();
                return;
            } else if (z5) {
                aVar.f(true, true);
                return;
            } else {
                aVar.e();
                return;
            }
        }
        if (z12) {
            w0 w0VarV = v();
            int i11 = this.G0;
            if (i11 < 0) {
                throw new IllegalArgumentException(n2.q.g(i11, "Bad id: "));
            }
            w0VarV.T(i11, 1);
        } else {
            w0 w0VarV2 = v();
            int i12 = this.G0;
            if (i12 < 0) {
                throw new IllegalArgumentException(n2.q.g(i12, "Bad id: "));
            }
            w0VarV2.x(new t0(w0VarV2, null, i12), z5);
        }
        this.G0 = -1;
    }

    public Dialog q0(Bundle bundle) {
        if (w0.K(3)) {
            toString();
        }
        return new e.r(c0(), this.D0);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Dialog r0() {
        Dialog dialog = this.J0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public final void s0(boolean z5) {
        this.E0 = z5;
        Dialog dialog = this.J0;
        if (dialog != null) {
            dialog.setCancelable(z5);
        }
    }

    public void t0(Dialog dialog, int i11) {
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void u0(w0 w0Var, String str) {
        this.L0 = false;
        this.M0 = true;
        w0Var.getClass();
        a aVar = new a(w0Var);
        aVar.f38560r = true;
        aVar.i(0, this, str, 1);
        aVar.e();
    }
}

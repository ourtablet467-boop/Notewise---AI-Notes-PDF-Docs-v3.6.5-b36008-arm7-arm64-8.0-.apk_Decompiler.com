package s1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import com.google.android.gms.internal.mlkit_vision_digital_ink.lw;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 extends e.q implements i0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38656e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt.a f38653b = new rt.a(new e0(this), 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.y f38654c = new androidx.lifecycle.y(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38657f = true;

    public f0() {
        getSavedStateRegistry().c("android:support:lifecycle", new e.i(this, 2));
        final int i11 = 0;
        addOnConfigurationChangedListener(new u0.a(this) { // from class: s1.d0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f0 f38624b;

            {
                this.f38624b = this;
            }

            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // u0.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        this.f38624b.f38653b.T();
                        break;
                    default:
                        this.f38624b.f38653b.T();
                        break;
                }
            }
        });
        final int i12 = 1;
        addOnNewIntentListener(new u0.a(this) { // from class: s1.d0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f0 f38624b;

            {
                this.f38624b = this;
            }

            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // u0.a
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        this.f38624b.f38653b.T();
                        break;
                    default:
                        this.f38624b.f38653b.T();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new e.j(this, i12));
    }

    public static boolean l(w0 w0Var) {
        androidx.lifecycle.o oVar = androidx.lifecycle.o.f1052d;
        boolean zL = false;
        while (true) {
            for (c0 c0Var : w0Var.f38789c.x()) {
                if (c0Var != null) {
                    e0 e0Var = c0Var.f38613w;
                    if ((e0Var == null ? null : e0Var.f38644f) != null) {
                        zL |= l(c0Var.r());
                    }
                    m1 m1Var = c0Var.q0;
                    if (m1Var != null) {
                        m1Var.b();
                        if (m1Var.f38714f.f1086d.a(androidx.lifecycle.o.f1053e)) {
                            c0Var.q0.f38714f.g(oVar);
                            zL = true;
                        }
                    }
                    if (c0Var.f38601p0.f1086d.a(androidx.lifecycle.o.f1053e)) {
                        c0Var.f38601p0.g(oVar);
                        zL = true;
                    }
                }
            }
            return zL;
        }
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f38655d);
            printWriter.print(" mResumed=");
            printWriter.print(this.f38656e);
            printWriter.print(" mStopped=");
            printWriter.print(this.f38657f);
            if (getApplication() != null) {
                new lw(this, getViewModelStore()).m(str2, printWriter);
            }
            ((e0) this.f38653b.f38411c).f38643e.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final x0 k() {
        return ((e0) this.f38653b.f38411c).f38643e;
    }

    @Override // e.q, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        this.f38653b.T();
        super.onActivityResult(i11, i12, intent);
    }

    @Override // e.q, i0.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f38654c.e(androidx.lifecycle.n.ON_CREATE);
        x0 x0Var = ((e0) this.f38653b.f38411c).f38643e;
        x0Var.I = false;
        x0Var.J = false;
        x0Var.P.f38844g = false;
        x0Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((e0) this.f38653b.f38411c).f38643e.f38792f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((e0) this.f38653b.f38411c).f38643e.l();
        this.f38654c.e(androidx.lifecycle.n.ON_DESTROY);
    }

    @Override // e.q, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        if (super.onMenuItemSelected(i11, menuItem)) {
            return true;
        }
        if (i11 == 6) {
            return ((e0) this.f38653b.f38411c).f38643e.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f38656e = false;
        ((e0) this.f38653b.f38411c).f38643e.u(5);
        this.f38654c.e(androidx.lifecycle.n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f38654c.e(androidx.lifecycle.n.ON_RESUME);
        x0 x0Var = ((e0) this.f38653b.f38411c).f38643e;
        x0Var.I = false;
        x0Var.J = false;
        x0Var.P.f38844g = false;
        x0Var.u(7);
    }

    @Override // e.q, android.app.Activity
    public final void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        this.f38653b.T();
        super.onRequestPermissionsResult(i11, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        rt.a aVar = this.f38653b;
        aVar.T();
        super.onResume();
        this.f38656e = true;
        ((e0) aVar.f38411c).f38643e.z(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        rt.a aVar = this.f38653b;
        aVar.T();
        e0 e0Var = (e0) aVar.f38411c;
        super.onStart();
        this.f38657f = false;
        if (!this.f38655d) {
            this.f38655d = true;
            x0 x0Var = e0Var.f38643e;
            x0Var.I = false;
            x0Var.J = false;
            x0Var.P.f38844g = false;
            x0Var.u(4);
        }
        e0Var.f38643e.z(true);
        this.f38654c.e(androidx.lifecycle.n.ON_START);
        x0 x0Var2 = e0Var.f38643e;
        x0Var2.I = false;
        x0Var2.J = false;
        x0Var2.P.f38844g = false;
        x0Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f38653b.T();
    }

    @Override // android.app.Activity
    public void onStop() {
        x0 x0VarK;
        super.onStop();
        this.f38657f = true;
        do {
            x0VarK = k();
            androidx.lifecycle.o oVar = androidx.lifecycle.o.f1050b;
        } while (l(x0VarK));
        x0 x0Var = ((e0) this.f38653b.f38411c).f38643e;
        x0Var.J = true;
        x0Var.P.f38844g = true;
        x0Var.u(4);
        this.f38654c.e(androidx.lifecycle.n.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((e0) this.f38653b.f38411c).f38643e.f38792f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}

package g5;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.ke;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t0 f19922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f19923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f19925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19927f;

    public static void b(s1 s1Var) {
        int i11 = s1Var.f20189j;
        if (s1Var.h()) {
            return;
        }
        if ((i11 & 4) == 0) {
            s1Var.b();
        }
    }

    public abstract boolean a(s1 s1Var, s1 s1Var2, ke keVar, ke keVar2);

    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final void c(s1 s1Var) {
        t0 t0Var = this.f19922a;
        if (t0Var != null) {
            RecyclerView recyclerView = t0Var.f20200a;
            boolean z5 = true;
            s1Var.p(true);
            View view = s1Var.f20180a;
            if (s1Var.f20187h != null && s1Var.f20188i == null) {
                s1Var.f20187h = null;
            }
            s1Var.f20188i = null;
            if ((s1Var.f20189j & 16) != 0) {
                return;
            }
            k1 k1Var = recyclerView.f1219d;
            recyclerView.n0();
            com.google.firebase.storage.d0 d0Var = recyclerView.f1222g;
            bf.b bVar = (bf.b) d0Var.f9685e;
            k9.i iVar = (k9.i) d0Var.f9684d;
            int i11 = d0Var.f9683c;
            if (i11 == 1) {
                if (((View) d0Var.f9687g) != view) {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
                }
            } else {
                if (i11 == 2) {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                try {
                    d0Var.f9683c = 2;
                    int iIndexOfChild = ((RecyclerView) iVar.f26186c).indexOfChild(view);
                    if (iIndexOfChild == -1) {
                        d0Var.M(view);
                    } else if (bVar.A(iIndexOfChild)) {
                        bVar.D(iIndexOfChild);
                        d0Var.M(view);
                        iVar.w(iIndexOfChild);
                    } else {
                        d0Var.f9683c = 0;
                    }
                    d0Var.f9683c = 0;
                    if (z5) {
                        s1 s1VarO = RecyclerView.O(view);
                        k1Var.m(s1VarO);
                        k1Var.j(s1VarO);
                        if (RecyclerView.f1210c1) {
                            Objects.toString(view);
                            recyclerView.toString();
                        }
                    }
                    recyclerView.p0(!z5);
                    if (!z5 && s1Var.l()) {
                        recyclerView.removeDetachedView(view, false);
                    }
                } catch (Throwable th2) {
                    d0Var.f9683c = 0;
                    throw th2;
                }
            }
            z5 = false;
            if (z5) {
                s1 s1VarO2 = RecyclerView.O(view);
                k1Var.m(s1VarO2);
                k1Var.j(s1VarO2);
                if (RecyclerView.f1210c1) {
                    Objects.toString(view);
                    recyclerView.toString();
                }
            }
            recyclerView.p0(!z5);
            if (!z5) {
                recyclerView.removeDetachedView(view, false);
            }
        }
    }

    public abstract void d(s1 s1Var);

    public abstract void e();

    public abstract boolean f();
}

package nc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.yygg.note.app.R;
import java.util.ArrayList;
import oa.ya;
import w5.d0;
import w5.o0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends o0 {
    public final q H;
    public final q I;
    public final ArrayList J;

    public l(q qVar, q qVar2) {
        this.J = new ArrayList();
        this.H = qVar;
        this.I = qVar2;
    }

    public static void V(ArrayList arrayList, q qVar, ViewGroup viewGroup, View view, boolean z5) {
        if (qVar == null) {
            return;
        }
        Animator animatorB = z5 ? qVar.b(view, viewGroup) : qVar.a(view, viewGroup);
        if (animatorB != null) {
            arrayList.add(animatorB);
        }
    }

    @Override // w5.o0
    public final Animator T(ViewGroup viewGroup, View view, d0 d0Var) {
        return W(viewGroup, view, true);
    }

    @Override // w5.o0
    public final Animator U(ViewGroup viewGroup, View view, d0 d0Var, d0 d0Var2) {
        return W(viewGroup, view, false);
    }

    public final AnimatorSet W(ViewGroup viewGroup, View view, boolean z5) {
        int iC;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        V(arrayList, this.H, viewGroup, view, z5);
        V(arrayList, this.I, viewGroup, view, z5);
        ArrayList arrayList2 = this.J;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            V(arrayList, (q) obj, viewGroup, view, z5);
        }
        Context context = viewGroup.getContext();
        RectF rectF = p.f30717a;
        if (this.f43919d == -1 && (iC = ya.c(context, R.attr.motionDurationLong1, -1)) != -1) {
            J(iC);
        }
        c2.a aVar = bb.a.f2598b;
        if (this.f43920e == null) {
            L(ya.d(context, R.attr.motionEasingEmphasizedInterpolator, aVar));
        }
        l2.f.b(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // w5.u
    public final boolean x() {
        return true;
    }

    public l() {
        f fVar = new f();
        n nVar = new n(true);
        nVar.f30715c = false;
        nVar.f30713a = 0.92f;
        this(fVar, nVar);
    }

    public l(boolean z5) {
        this(new o(z5 ? 8388613 : 8388611), new f());
    }
}

package s1;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import na.wh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f38679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AnimatorSet f38680d;

    public h(f animatorInfo) {
        Intrinsics.checkNotNullParameter(animatorInfo, "animatorInfo");
        this.f38679c = animatorInfo;
    }

    @Override // s1.p1
    public final void b(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        AnimatorSet animatorSet = this.f38680d;
        f fVar = this.f38679c;
        if (animatorSet == null) {
            ((q1) fVar.f21090c).c(this);
            return;
        }
        q1 q1Var = (q1) fVar.f21090c;
        if (q1Var.f38747g) {
            j.f38690a.a(animatorSet);
        } else {
            animatorSet.end();
        }
        if (w0.K(2)) {
            q1Var.toString();
        }
    }

    @Override // s1.p1
    public final void c(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        q1 q1Var = (q1) this.f38679c.f21090c;
        AnimatorSet animatorSet = this.f38680d;
        if (animatorSet == null) {
            q1Var.c(this);
            return;
        }
        animatorSet.start();
        if (w0.K(2)) {
            Objects.toString(q1Var);
        }
    }

    @Override // s1.p1
    public final void d(e.c backEvent, ViewGroup container) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        Intrinsics.checkNotNullParameter(container, "container");
        q1 q1Var = (q1) this.f38679c.f21090c;
        AnimatorSet animatorSet = this.f38680d;
        if (animatorSet == null) {
            q1Var.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT >= 34 && q1Var.f38743c.f38596n) {
            if (w0.K(2)) {
                q1Var.toString();
            }
            long jA = i.f38685a.a(animatorSet);
            long j11 = (long) (backEvent.f17316c * jA);
            if (j11 == 0) {
                j11 = 1;
            }
            if (j11 == jA) {
                j11 = jA - 1;
            }
            if (w0.K(2)) {
                animatorSet.toString();
                q1Var.toString();
            }
            j.f38690a.b(animatorSet, j11);
        }
    }

    @Override // s1.p1
    public final void e(ViewGroup container) {
        h hVar;
        Intrinsics.checkNotNullParameter(container, "container");
        f fVar = this.f38679c;
        if (fVar.u()) {
            return;
        }
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        wh whVarG = fVar.G(context);
        this.f38680d = whVarG != null ? (AnimatorSet) whVarG.f30605d : null;
        q1 q1Var = (q1) fVar.f21090c;
        c0 c0Var = q1Var.f38743c;
        boolean z5 = q1Var.f38741a == s1.f38764d;
        View view = c0Var.I;
        container.startViewTransition(view);
        AnimatorSet animatorSet = this.f38680d;
        if (animatorSet != null) {
            hVar = this;
            animatorSet.addListener(new g(container, view, z5, q1Var, hVar));
        } else {
            hVar = this;
        }
        AnimatorSet animatorSet2 = hVar.f38680d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}

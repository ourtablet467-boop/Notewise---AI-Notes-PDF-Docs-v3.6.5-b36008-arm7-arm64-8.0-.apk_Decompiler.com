package w5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends AnimatorListenerAdapter implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f43872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f43873b = false;

    public f(View view) {
        this.f43872a = view;
    }

    @Override // w5.s
    public final void a() {
        View view = this.f43872a;
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(view.getVisibility() == 0 ? f0.f43874a.a(view) : 0.0f));
    }

    @Override // w5.s
    public final void b(u uVar) {
    }

    @Override // w5.s
    public final void c(u uVar) {
    }

    @Override // w5.s
    public final void d(u uVar) {
    }

    @Override // w5.s
    public final void e() {
        this.f43872a.setTag(R.id.transition_pause_alpha, null);
    }

    @Override // w5.s
    public final void f(u uVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        f0.f43874a.b(this.f43872a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f43872a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f43873b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z5) {
        boolean z11 = this.f43873b;
        View view = this.f43872a;
        if (z11) {
            view.setLayerType(0, null);
        }
        if (!z5) {
            k0 k0Var = f0.f43874a;
            k0Var.b(view, 1.0f);
            k0Var.getClass();
        }
    }
}

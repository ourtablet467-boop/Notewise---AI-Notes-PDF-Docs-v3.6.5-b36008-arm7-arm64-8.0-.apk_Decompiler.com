package w5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends AnimatorListenerAdapter implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f43894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f43895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f43896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43897d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f43898e;

    public n0(o0 o0Var, ViewGroup viewGroup, View view, View view2) {
        this.f43898e = o0Var;
        this.f43894a = viewGroup;
        this.f43895b = view;
        this.f43896c = view2;
    }

    @Override // w5.s
    public final void a() {
    }

    @Override // w5.s
    public final void c(u uVar) {
    }

    @Override // w5.s
    public final void d(u uVar) {
        uVar.E(this);
    }

    @Override // w5.s
    public final void e() {
    }

    @Override // w5.s
    public final void f(u uVar) {
        if (this.f43897d) {
            g();
        }
    }

    public final void g() {
        this.f43896c.setTag(R.id.save_overlay_view, null);
        this.f43894a.getOverlay().remove(this.f43895b);
        this.f43897d = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f43894a.getOverlay().remove(this.f43895b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f43895b;
        if (view.getParent() == null) {
            this.f43894a.getOverlay().add(view);
        } else {
            this.f43898e.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z5) {
        if (z5) {
            View view = this.f43896c;
            View view2 = this.f43895b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f43894a.getOverlay().add(view2);
            this.f43897d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z5) {
        if (!z5) {
            g();
        }
    }
}

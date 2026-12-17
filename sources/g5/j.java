package g5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f20061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f20063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f20065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f20066f;

    public j(n nVar, s1 s1Var, int i11, View view, int i12, ViewPropertyAnimator viewPropertyAnimator) {
        this.f20066f = nVar;
        this.f20061a = s1Var;
        this.f20062b = i11;
        this.f20063c = view;
        this.f20064d = i12;
        this.f20065e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i11 = this.f20062b;
        View view = this.f20063c;
        if (i11 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f20064d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f20065e.setListener(null);
        n nVar = this.f20066f;
        s1 s1Var = this.f20061a;
        nVar.c(s1Var);
        nVar.f20123p.remove(s1Var);
        nVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f20066f.getClass();
    }
}

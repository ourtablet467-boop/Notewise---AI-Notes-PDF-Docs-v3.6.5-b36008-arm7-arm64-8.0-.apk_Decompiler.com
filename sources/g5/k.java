package g5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f20074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f20075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f20076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f20077e;

    public /* synthetic */ k(n nVar, l lVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i11) {
        this.f20073a = i11;
        this.f20077e = nVar;
        this.f20074b = lVar;
        this.f20075c = viewPropertyAnimator;
        this.f20076d = view;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f20073a) {
            case 0:
                this.f20075c.setListener(null);
                View view = this.f20076d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                l lVar = this.f20074b;
                s1 s1Var = lVar.f20100a;
                n nVar = this.f20077e;
                nVar.c(s1Var);
                nVar.f20125r.remove(lVar.f20100a);
                nVar.i();
                break;
            default:
                this.f20075c.setListener(null);
                View view2 = this.f20076d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                l lVar2 = this.f20074b;
                s1 s1Var2 = lVar2.f20101b;
                n nVar2 = this.f20077e;
                nVar2.c(s1Var2);
                nVar2.f20125r.remove(lVar2.f20101b);
                nVar2.i();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f20073a) {
            case 0:
                s1 s1Var = this.f20074b.f20100a;
                this.f20077e.getClass();
                break;
            default:
                s1 s1Var2 = this.f20074b.f20101b;
                this.f20077e.getClass();
                break;
        }
    }
}

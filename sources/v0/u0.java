package v0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41910c;

    public /* synthetic */ u0(Object obj, View view, int i11) {
        this.f41908a = i11;
        this.f41910c = obj;
        this.f41909b = view;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f41908a) {
            case 0:
                ((w0) this.f41910c).a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f41908a) {
            case 0:
                ((w0) this.f41910c).c();
                break;
            case 1:
                ((f1) this.f41910c).f41819a.d(1.0f);
                a1.e((View) this.f41909b);
                break;
            default:
                ((w.e) this.f41910c).remove(animator);
                ((w5.u) this.f41909b).f43930p.remove(animator);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f41908a) {
            case 0:
                ((w0) this.f41910c).b();
                return;
            case 2:
                ((w5.u) this.f41909b).f43930p.add(animator);
                return;
        }
        super.onAnimationStart(animator);
    }

    public u0(w5.u uVar, w.e eVar) {
        this.f41908a = 2;
        this.f41909b = uVar;
        this.f41910c = eVar;
    }
}

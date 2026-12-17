package yb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f46088b;

    public /* synthetic */ i(j jVar, int i11) {
        this.f46087a = i11;
        this.f46088b = jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f46087a) {
            case 1:
                super.onAnimationEnd(animator);
                j jVar = this.f46088b;
                jVar.d();
                c cVar = jVar.k;
                if (cVar != null) {
                    cVar.a((r) jVar.f5422b);
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f46087a) {
            case 0:
                super.onAnimationRepeat(animator);
                j jVar = this.f46088b;
                jVar.f46098h = (jVar.f46098h + j.f46090m.length) % jVar.f46097g.f46053e.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}

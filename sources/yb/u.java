package yb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f46168b;

    public /* synthetic */ u(v vVar, int i11) {
        this.f46167a = i11;
        this.f46168b = vVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f46167a) {
            case 1:
                super.onAnimationEnd(animator);
                v vVar = this.f46168b;
                vVar.d();
                c cVar = vVar.k;
                if (cVar != null) {
                    cVar.a((r) vVar.f5422b);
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
        switch (this.f46167a) {
            case 0:
                super.onAnimationRepeat(animator);
                v vVar = this.f46168b;
                vVar.f46176h = (vVar.f46176h + 1) % vVar.f46175g.f46053e.length;
                vVar.f46177i = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}

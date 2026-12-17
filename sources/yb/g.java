package yb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f46074b;

    public /* synthetic */ g(h hVar, int i11) {
        this.f46073a = i11;
        this.f46074b = hVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f46073a) {
            case 1:
                super.onAnimationEnd(animator);
                h hVar = this.f46074b;
                hVar.d();
                c cVar = hVar.k;
                if (cVar != null) {
                    cVar.a((r) hVar.f5422b);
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
        switch (this.f46073a) {
            case 0:
                super.onAnimationRepeat(animator);
                h hVar = this.f46074b;
                hVar.f46084h = (hVar.f46084h + 4) % hVar.f46083g.f46053e.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}

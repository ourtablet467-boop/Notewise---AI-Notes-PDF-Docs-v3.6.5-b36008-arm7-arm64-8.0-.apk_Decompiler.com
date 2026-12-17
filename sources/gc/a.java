package gc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f20418b;

    public /* synthetic */ a(h hVar, int i11) {
        this.f20417a = i11;
        this.f20418b = hVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f20417a) {
            case 0:
                this.f20418b.c();
                break;
            case 1:
                this.f20418b.d();
                break;
            case 2:
                this.f20418b.c();
                break;
            default:
                this.f20418b.d();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f20417a) {
            case 1:
                h hVar = this.f20418b;
                i iVar = hVar.f20451j;
                int i11 = hVar.f20444c;
                int i12 = hVar.f20442a;
                SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) iVar;
                snackbarContentLayout.f9110b.setAlpha(0.0f);
                long j11 = i12;
                ViewPropertyAnimator duration = snackbarContentLayout.f9110b.animate().alpha(1.0f).setDuration(j11);
                TimeInterpolator timeInterpolator = snackbarContentLayout.f9112d;
                long j12 = i11 - i12;
                duration.setInterpolator(timeInterpolator).setStartDelay(j12).start();
                if (snackbarContentLayout.f9111c.getVisibility() == 0) {
                    snackbarContentLayout.f9111c.setAlpha(0.0f);
                    snackbarContentLayout.f9111c.animate().alpha(1.0f).setDuration(j11).setInterpolator(timeInterpolator).setStartDelay(j12).start();
                }
                break;
            case 2:
                h hVar2 = this.f20418b;
                i iVar2 = hVar2.f20451j;
                int i13 = hVar2.f20443b;
                SnackbarContentLayout snackbarContentLayout2 = (SnackbarContentLayout) iVar2;
                snackbarContentLayout2.f9110b.setAlpha(1.0f);
                long j13 = i13;
                ViewPropertyAnimator duration2 = snackbarContentLayout2.f9110b.animate().alpha(0.0f).setDuration(j13);
                TimeInterpolator timeInterpolator2 = snackbarContentLayout2.f9112d;
                long j14 = 0;
                duration2.setInterpolator(timeInterpolator2).setStartDelay(j14).start();
                if (snackbarContentLayout2.f9111c.getVisibility() == 0) {
                    snackbarContentLayout2.f9111c.setAlpha(1.0f);
                    snackbarContentLayout2.f9111c.animate().alpha(0.0f).setDuration(j13).setInterpolator(timeInterpolator2).setStartDelay(j14).start();
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ a(h hVar, int i11, int i12) {
        this.f20417a = i12;
        this.f20418b = hVar;
    }
}

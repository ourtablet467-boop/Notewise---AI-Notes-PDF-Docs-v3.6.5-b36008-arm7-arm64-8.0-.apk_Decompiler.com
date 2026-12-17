package nc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.yygg.note.app.shared.ui.AISingleSparkleAnimationView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f30671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f30672c;

    public /* synthetic */ e(View view, float f10, int i11) {
        this.f30670a = i11;
        this.f30671b = view;
        this.f30672c = f10;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i11 = this.f30670a;
        float f10 = this.f30672c;
        View view = this.f30671b;
        switch (i11) {
            case 0:
                view.setAlpha(f10);
                break;
            case 1:
                view.setTranslationX(f10);
                break;
            case 2:
                view.setTranslationY(f10);
                break;
            default:
                AISingleSparkleAnimationView aISingleSparkleAnimationView = (AISingleSparkleAnimationView) view;
                if (aISingleSparkleAnimationView.isAttachedToWindow()) {
                    int i12 = AISingleSparkleAnimationView.f15447h;
                    aISingleSparkleAnimationView.a(0L, f10);
                }
                break;
        }
    }
}

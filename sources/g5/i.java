package g5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.yygg.note.app.note.ai.magicselect.AIMagicSelectView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f20045e;

    public /* synthetic */ i(int i11, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f20041a = i11;
        this.f20045e = obj;
        this.f20042b = obj2;
        this.f20044d = obj3;
        this.f20043c = obj4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f20041a) {
            case 1:
                ((View) this.f20043c).setAlpha(1.0f);
                break;
            case 2:
                ((boolean[]) this.f20042b)[0] = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f20041a) {
            case 0:
                ((ViewPropertyAnimator) this.f20044d).setListener(null);
                ((View) this.f20043c).setAlpha(1.0f);
                n nVar = (n) this.f20045e;
                s1 s1Var = (s1) this.f20042b;
                nVar.c(s1Var);
                nVar.f20124q.remove(s1Var);
                nVar.i();
                break;
            case 1:
                ((ViewPropertyAnimator) this.f20044d).setListener(null);
                n nVar2 = (n) this.f20045e;
                s1 s1Var2 = (s1) this.f20042b;
                nVar2.c(s1Var2);
                nVar2.f20122o.remove(s1Var2);
                nVar2.i();
                break;
            default:
                AIMagicSelectView aIMagicSelectView = (AIMagicSelectView) this.f20045e;
                if (!((boolean[]) this.f20042b)[0]) {
                    if (aIMagicSelectView.C == 2) {
                        aIMagicSelectView.C = 5;
                        aIMagicSelectView.e((RectF) this.f20044d);
                        aIMagicSelectView.invalidate();
                        ((ae.q) this.f20043c).run();
                    }
                }
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f20041a) {
            case 0:
                ((n) this.f20045e).getClass();
                break;
            case 1:
                ((n) this.f20045e).getClass();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public i(n nVar, s1 s1Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f20041a = 1;
        this.f20045e = nVar;
        this.f20042b = s1Var;
        this.f20043c = view;
        this.f20044d = viewPropertyAnimator;
    }
}

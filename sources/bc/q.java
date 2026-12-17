package bc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f2645b;

    public /* synthetic */ q(s sVar, int i11) {
        this.f2644a = i11;
        this.f2645b = sVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2644a) {
            case 0:
                s sVar = this.f2645b;
                if (!((SearchView) sVar.f2651c).h()) {
                    ((SearchView) sVar.f2651c).j();
                }
                ((SearchView) sVar.f2651c).setTransitionState(m.f2633e);
                break;
            case 1:
                s sVar2 = this.f2645b;
                ((ClippableRoundedCornerLayout) sVar2.f2654f).setVisibility(8);
                if (!((SearchView) sVar2.f2651c).h()) {
                    ((SearchView) sVar2.f2651c).f();
                }
                ((SearchView) sVar2.f2651c).setTransitionState(m.f2631c);
                break;
            case 2:
                s sVar3 = this.f2645b;
                if (!((SearchView) sVar3.f2651c).h()) {
                    ((SearchView) sVar3.f2651c).j();
                }
                ((SearchView) sVar3.f2651c).setTransitionState(m.f2633e);
                break;
            default:
                s sVar4 = this.f2645b;
                ((ClippableRoundedCornerLayout) sVar4.f2654f).setVisibility(8);
                if (!((SearchView) sVar4.f2651c).h()) {
                    ((SearchView) sVar4.f2651c).f();
                }
                ((SearchView) sVar4.f2651c).setTransitionState(m.f2631c);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2644a) {
            case 0:
                s sVar = this.f2645b;
                ((ClippableRoundedCornerLayout) sVar.f2654f).setVisibility(0);
                SearchBar searchBar = (SearchBar) sVar.f2663p;
                searchBar.C0.getClass();
                View centerView = searchBar.getCenterView();
                if (centerView != null) {
                    centerView.setAlpha(0.0f);
                }
                break;
            case 1:
                ((SearchView) this.f2645b.f2651c).setTransitionState(m.f2630b);
                break;
            case 2:
                s sVar2 = this.f2645b;
                ((ClippableRoundedCornerLayout) sVar2.f2654f).setVisibility(0);
                ((SearchView) sVar2.f2651c).setTransitionState(m.f2632d);
                break;
            default:
                ((SearchView) this.f2645b.f2651c).setTransitionState(m.f2630b);
                break;
        }
    }
}

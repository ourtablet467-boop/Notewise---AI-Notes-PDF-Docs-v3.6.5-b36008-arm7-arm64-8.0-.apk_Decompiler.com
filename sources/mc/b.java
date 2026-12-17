package mc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f29168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f29169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f29170c;

    public b(boolean z5, View view, View view2) {
        this.f29168a = z5;
        this.f29169b = view;
        this.f29170c = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f29168a) {
            this.f29169b.setVisibility(4);
            View view = this.f29170c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (this.f29168a) {
            this.f29169b.setVisibility(0);
            View view = this.f29170c;
            view.setAlpha(0.0f);
            view.setVisibility(4);
        }
    }
}

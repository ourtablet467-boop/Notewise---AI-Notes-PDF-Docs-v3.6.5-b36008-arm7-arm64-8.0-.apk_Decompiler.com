package jc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f24984b;

    public /* synthetic */ c(d dVar, int i11) {
        this.f24983a = i11;
        this.f24984b = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f24983a) {
            case 1:
                this.f24984b.f25034b.h(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f24983a) {
            case 0:
                this.f24984b.f25034b.h(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}

package wb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f44164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f44166c;

    public i(j jVar, boolean z5, int i11) {
        this.f44166c = jVar;
        this.f44164a = z5;
        this.f44165b = i11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        j jVar = this.f44166c;
        jVar.f44149b.setTranslationX(0.0f);
        jVar.a(0.0f, this.f44164a, this.f44165b);
    }
}

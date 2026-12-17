package jc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import p.w0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f25038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f25040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f25041e;

    public o(q qVar, int i11, TextView textView, int i12, TextView textView2) {
        this.f25041e = qVar;
        this.f25037a = i11;
        this.f25038b = textView;
        this.f25039c = i12;
        this.f25040d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        w0 w0Var;
        int i11 = this.f25037a;
        q qVar = this.f25041e;
        qVar.f25055n = i11;
        qVar.f25053l = null;
        TextView textView = this.f25038b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f25039c == 1 && (w0Var = qVar.f25059r) != null) {
                w0Var.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f25040d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f25040d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}

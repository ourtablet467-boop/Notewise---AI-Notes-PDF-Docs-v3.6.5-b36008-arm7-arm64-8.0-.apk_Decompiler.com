package w5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import oa.wa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends AnimatorListenerAdapter implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f43888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f43890c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f43892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43893f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43891d = true;

    public m0(View view, int i11) {
        this.f43888a = view;
        this.f43889b = i11;
        this.f43890c = (ViewGroup) view.getParent();
        g(true);
    }

    @Override // w5.s
    public final void a() {
        g(false);
        if (!this.f43893f) {
            f0.b(this.f43888a, this.f43889b);
        }
    }

    @Override // w5.s
    public final void c(u uVar) {
    }

    @Override // w5.s
    public final void d(u uVar) {
        uVar.E(this);
    }

    @Override // w5.s
    public final void e() {
        g(true);
        if (!this.f43893f) {
            f0.b(this.f43888a, 0);
        }
    }

    @Override // w5.s
    public final void f(u uVar) {
    }

    public final void g(boolean z5) {
        ViewGroup viewGroup;
        if (this.f43891d && this.f43892e != z5 && (viewGroup = this.f43890c) != null) {
            this.f43892e = z5;
            wa.a(viewGroup, z5);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f43893f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f43893f) {
            f0.b(this.f43888a, this.f43889b);
            ViewGroup viewGroup = this.f43890c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        g(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z5) {
        if (z5) {
            f0.b(this.f43888a, 0);
            ViewGroup viewGroup = this.f43890c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z5) {
        if (!z5) {
            if (!this.f43893f) {
                f0.b(this.f43888a, this.f43889b);
                ViewGroup viewGroup = this.f43890c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }
    }
}

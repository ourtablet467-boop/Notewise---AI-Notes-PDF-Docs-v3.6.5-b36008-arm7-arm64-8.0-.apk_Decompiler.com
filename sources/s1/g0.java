package s1;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f38672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f38673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38676f;

    public g0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f38676f = true;
        this.f38672b = viewGroup;
        this.f38673c = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j11, Transformation transformation) {
        this.f38676f = true;
        if (this.f38674d) {
            return !this.f38675e;
        }
        if (!super.getTransformation(j11, transformation)) {
            this.f38674d = true;
            v0.w.a(this.f38672b, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = this.f38674d;
        ViewGroup viewGroup = this.f38672b;
        if (z5 || !this.f38676f) {
            viewGroup.endViewTransition(this.f38673c);
            this.f38675e = true;
        } else {
            this.f38676f = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j11, Transformation transformation, float f10) {
        this.f38676f = true;
        if (this.f38674d) {
            return !this.f38675e;
        }
        if (!super.getTransformation(j11, transformation, f10)) {
            this.f38674d = true;
            v0.w.a(this.f38672b, this);
        }
        return true;
    }
}

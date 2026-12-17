package e;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f17319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f17320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f17321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f17322d;

    public c0(z zVar, z zVar2, a0 a0Var, a0 a0Var2) {
        this.f17319a = zVar;
        this.f17320b = zVar2;
        this.f17321c = a0Var;
        this.f17322d = a0Var2;
    }

    public final void onBackCancelled() {
        this.f17322d.invoke();
    }

    public final void onBackInvoked() {
        this.f17321c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        this.f17320b.invoke(new c(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        this.f17319a.invoke(new c(backEvent));
    }
}

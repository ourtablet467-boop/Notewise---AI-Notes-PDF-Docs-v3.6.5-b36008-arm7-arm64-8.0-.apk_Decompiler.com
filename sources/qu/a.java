package qu;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ay.d0;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f36923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f36924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f36925c;

    public a(c cVar, float f10, d0 d0Var) {
        this.f36925c = cVar;
        this.f36923a = f10;
        this.f36924b = d0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        c cVar = this.f36925c;
        cVar.f36941l = null;
        if (this.f36923a == 0.0f) {
            b bVar = cVar.f36940j;
            if (!Objects.equals(bVar != null ? bVar.f36927c : null, this.f36924b)) {
                cVar.k = null;
            }
        }
        cVar.d();
    }
}

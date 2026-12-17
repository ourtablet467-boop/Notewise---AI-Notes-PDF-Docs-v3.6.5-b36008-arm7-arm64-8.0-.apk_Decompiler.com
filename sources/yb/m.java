package yb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f46119b;

    public /* synthetic */ m(n nVar, int i11) {
        this.f46118a = i11;
        this.f46119b = nVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f46118a) {
            case 1:
                super.onAnimationEnd(animator);
                n nVar = this.f46119b;
                super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
                ArrayList arrayList = nVar.f46127h;
                if (arrayList != null && !nVar.f46128i) {
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        ((c) obj).a(nVar);
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f46118a) {
            case 0:
                super.onAnimationStart(animator);
                n nVar = this.f46119b;
                ArrayList arrayList = nVar.f46127h;
                if (arrayList != null && !nVar.f46128i) {
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        ((c) obj).b(nVar);
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}

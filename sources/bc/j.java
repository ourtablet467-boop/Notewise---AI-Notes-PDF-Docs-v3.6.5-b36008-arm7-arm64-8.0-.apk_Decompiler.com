package bc;

import android.animation.AnimatorSet;
import com.google.android.material.internal.ClippableRoundedCornerLayout;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f2627c;

    public /* synthetic */ j(s sVar, int i11) {
        this.f2626b = i11;
        this.f2627c = sVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2626b) {
            case 0:
                this.f2627c.l();
                break;
            case 1:
                s sVar = this.f2627c;
                AnimatorSet animatorSetD = sVar.d(true);
                animatorSetD.addListener(new q(sVar, 0));
                animatorSetD.start();
                break;
            default:
                s sVar2 = this.f2627c;
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) sVar2.f2654f;
                clippableRoundedCornerLayout.setTranslationY(clippableRoundedCornerLayout.getHeight());
                AnimatorSet animatorSetG = sVar2.g(true);
                animatorSetG.addListener(new q(sVar2, 2));
                animatorSetG.start();
                break;
        }
    }
}

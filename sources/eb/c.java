package eb;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18026a;

    public final ViewPropertyAnimator a(View view, int i11) {
        switch (this.f18026a) {
            case 0:
                return view.animate().translationY(i11);
            case 1:
                return view.animate().translationX(-i11);
            default:
                return view.animate().translationX(i11);
        }
    }
}

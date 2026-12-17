package d6;

import android.view.View;
import android.view.ViewGroup;
import g5.d1;
import g5.e1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements e1 {
    @Override // g5.e1
    public final void b(View view) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.e1
    public final void c(View view) {
        d1 d1Var = (d1) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) d1Var).width != -1 || ((ViewGroup.MarginLayoutParams) d1Var).height != -1) {
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }
}

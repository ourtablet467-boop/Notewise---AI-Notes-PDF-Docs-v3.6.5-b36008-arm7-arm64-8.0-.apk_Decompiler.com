package s1;

import android.view.View;
import na.ah;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x extends ah {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f38812b;

    public x(c0 c0Var) {
        this.f38812b = c0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // na.ah
    public final View b(int i11) {
        c0 c0Var = this.f38812b;
        View view = c0Var.I;
        if (view != null) {
            return view.findViewById(i11);
        }
        throw new IllegalStateException("Fragment " + c0Var + " does not have a view");
    }

    @Override // na.ah
    public final boolean c() {
        return this.f38812b.I != null;
    }
}

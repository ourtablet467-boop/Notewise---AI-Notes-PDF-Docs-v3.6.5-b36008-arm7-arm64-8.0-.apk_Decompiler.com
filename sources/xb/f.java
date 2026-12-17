package xb;

import android.content.Context;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends o.k {
    public final Class A;
    public final int B;

    public f(Context context, Class cls, int i11) {
        super(context);
        this.A = cls;
        this.B = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o.k
    public final o.m a(int i11, int i12, int i13, CharSequence charSequence) {
        int size = this.f31178g.size() + 1;
        int i14 = this.B;
        if (size > i14) {
            String simpleName = this.A.getSimpleName();
            throw new IllegalArgumentException(a2.b.k(a2.b.n(i14, "Maximum number of items supported by ", simpleName, " is ", ". Limit can be checked with "), simpleName, "#getMaxItemCount()"));
        }
        w();
        o.m mVarA = super.a(i11, i12, i13, charSequence);
        v();
        return mVarA;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o.k, android.view.Menu
    public final SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.A.getSimpleName().concat(" does not support submenus"));
    }
}

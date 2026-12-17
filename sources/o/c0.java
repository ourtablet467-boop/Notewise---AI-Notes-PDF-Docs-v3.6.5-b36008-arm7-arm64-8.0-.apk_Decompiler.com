package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class c0 extends k implements SubMenu {
    public final k A;
    public final m B;

    public c0(Context context, k kVar, m mVar) {
        super(context);
        this.A = kVar;
        this.B = mVar;
    }

    @Override // o.k
    public final boolean d(m mVar) {
        return this.A.d(mVar);
    }

    @Override // o.k
    public final boolean e(k kVar, MenuItem menuItem) {
        return super.e(kVar, menuItem) || this.A.e(kVar, menuItem);
    }

    @Override // o.k
    public final boolean f(m mVar) {
        return this.A.f(mVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.B;
    }

    @Override // o.k
    public final String j() {
        m mVar = this.B;
        int i11 = mVar != null ? mVar.f31199b : 0;
        if (i11 == 0) {
            return null;
        }
        return n2.q.g(i11, "android:menu:actionviewstates:");
    }

    @Override // o.k
    public final k k() {
        return this.A.k();
    }

    @Override // o.k
    public final boolean m() {
        return this.A.m();
    }

    @Override // o.k
    public final boolean n() {
        return this.A.n();
    }

    @Override // o.k
    public final boolean o() {
        return this.A.o();
    }

    @Override // o.k, android.view.Menu
    public final void setGroupDividerEnabled(boolean z5) {
        this.A.setGroupDividerEnabled(z5);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.B.setIcon(drawable);
        return this;
    }

    @Override // o.k, android.view.Menu
    public final void setQwertyMode(boolean z5) {
        this.A.setQwertyMode(z5);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i11) {
        u(0, null, i11, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i11) {
        u(i11, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i11) {
        this.B.setIcon(i11);
        return this;
    }
}

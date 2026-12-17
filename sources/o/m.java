package o;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.huawei.hms.network.embedded.p9;
import java.util.ArrayList;
import na.n0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements p0.a {
    public View A;
    public n B;
    public MenuItem.OnActionExpandListener C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f31203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f31204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Intent f31205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public char f31206i;
    public char k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f31209m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final k f31211o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c0 f31212p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f31213q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f31214r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f31215s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f31222z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f31207j = p9.b.k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f31208l = p9.b.k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f31210n = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f31216t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PorterDuff.Mode f31217u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f31218v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f31219w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f31220x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f31221y = 16;
    public boolean D = false;

    public m(k kVar, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15) {
        this.f31211o = kVar;
        this.f31199b = i12;
        this.f31200c = i11;
        this.f31201d = i13;
        this.f31202e = i14;
        this.f31203f = charSequence;
        this.f31222z = i15;
    }

    public static void c(int i11, int i12, String str, StringBuilder sb2) {
        if ((i11 & i12) == i12) {
            sb2.append(str);
        }
    }

    @Override // p0.a
    public final n a() {
        return this.B;
    }

    @Override // p0.a
    public final p0.a b(n nVar) {
        this.A = null;
        this.B = nVar;
        this.f31211o.p(true);
        n nVar2 = this.B;
        if (nVar2 != null) {
            nVar2.f31223a = new i0.j(this, 16);
            nVar2.f31224b.setVisibilityListener(nVar2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f31222z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f31211o.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f31220x && (this.f31218v || this.f31219w)) {
            drawable = drawable.mutate();
            if (this.f31218v) {
                drawable.setTintList(this.f31216t);
            }
            if (this.f31219w) {
                drawable.setTintMode(this.f31217u);
            }
            this.f31220x = false;
        }
        return drawable;
    }

    public final boolean e() {
        n nVar;
        if ((this.f31222z & 8) != 0) {
            if (this.A == null && (nVar = this.B) != null) {
                this.A = nVar.f31224b.onCreateActionView(this);
            }
            if (this.A != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        MenuItem.OnActionExpandListener onActionExpandListener;
        if (e() && ((onActionExpandListener = this.C) == null || onActionExpandListener.onMenuItemActionExpand(this))) {
            return this.f31211o.f(this);
        }
        return false;
    }

    public final void f(boolean z5) {
        if (z5) {
            this.f31221y |= 32;
        } else {
            this.f31221y &= -33;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        n nVar = this.B;
        if (nVar == null) {
            return null;
        }
        View viewOnCreateActionView = nVar.f31224b.onCreateActionView(this);
        this.A = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p0.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f31208l;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.k;
    }

    @Override // p0.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f31214r;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f31200c;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f31209m;
        if (drawable != null) {
            return d(drawable);
        }
        int i11 = this.f31210n;
        if (i11 == 0) {
            return null;
        }
        Drawable drawableA = n0.a(this.f31211o.f31173b, i11);
        this.f31210n = 0;
        this.f31209m = drawableA;
        return d(drawableA);
    }

    @Override // p0.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f31216t;
    }

    @Override // p0.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f31217u;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f31205h;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f31199b;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p0.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f31207j;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f31206i;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f31201d;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f31212p;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f31203f;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f31204g;
        return charSequence != null ? charSequence : this.f31203f;
    }

    @Override // p0.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f31215s;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f31212p != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f31221y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f31221y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f31221y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        n nVar = this.B;
        if (nVar == null || !nVar.f31224b.overridesItemVisibility()) {
            return (this.f31221y & 8) == 0;
        }
        return (this.f31221y & 8) == 0 && this.B.f31224b.isVisible();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i11;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i11 = this.f31199b) > 0) {
            view.setId(i11);
        }
        k kVar = this.f31211o;
        kVar.f31182l = true;
        kVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c8) {
        if (this.k == c8) {
            return this;
        }
        this.k = Character.toLowerCase(c8);
        this.f31211o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z5) {
        int i11 = this.f31221y;
        int i12 = (z5 ? 1 : 0) | (i11 & (-2));
        this.f31221y = i12;
        if (i11 != i12) {
            this.f31211o.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z5) {
        int i11 = this.f31221y;
        int i12 = i11 & 4;
        int i13 = 2;
        k kVar = this.f31211o;
        if (i12 == 0) {
            int i14 = i11 & (-3);
            if (!z5) {
                i13 = 0;
            }
            int i15 = i14 | i13;
            this.f31221y = i15;
            if (i11 != i15) {
                kVar.p(false);
            }
            return this;
        }
        ArrayList arrayList = kVar.f31178g;
        int size = arrayList.size();
        kVar.w();
        for (int i16 = 0; i16 < size; i16++) {
            m mVar = (m) arrayList.get(i16);
            if (mVar.f31200c == this.f31200c && (mVar.f31221y & 4) != 0) {
                if (mVar.isCheckable()) {
                    boolean z11 = mVar == this;
                    int i17 = mVar.f31221y;
                    int i18 = (z11 ? 2 : 0) | (i17 & (-3));
                    mVar.f31221y = i18;
                    if (i17 != i18) {
                        mVar.f31211o.p(false);
                    }
                }
            }
        }
        kVar.v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z5) {
        if (z5) {
            this.f31221y |= 16;
        } else {
            this.f31221y &= -17;
        }
        this.f31211o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f31210n = 0;
        this.f31209m = drawable;
        this.f31220x = true;
        this.f31211o.p(false);
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f31216t = colorStateList;
        this.f31218v = true;
        this.f31220x = true;
        this.f31211o.p(false);
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f31217u = mode;
        this.f31219w = true;
        this.f31220x = true;
        this.f31211o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f31205h = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c8) {
        if (this.f31206i == c8) {
            return this;
        }
        this.f31206i = c8;
        this.f31211o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f31213q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c8, char c11) {
        this.f31206i = c8;
        this.k = Character.toLowerCase(c11);
        this.f31211o.p(false);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.MenuItem
    public final void setShowAsAction(int i11) {
        int i12 = i11 & 3;
        if (i12 != 0 && i12 != 1 && i12 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f31222z = i11;
        k kVar = this.f31211o;
        kVar.f31182l = true;
        kVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i11) {
        setShowAsAction(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f31203f = charSequence;
        this.f31211o.p(false);
        c0 c0Var = this.f31212p;
        if (c0Var != null) {
            c0Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f31204g = charSequence;
        this.f31211o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z5) {
        int i11 = this.f31221y;
        int i12 = (z5 ? 0 : 8) | (i11 & (-9));
        this.f31221y = i12;
        if (i11 != i12) {
            k kVar = this.f31211o;
            kVar.f31180i = true;
            kVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f31203f;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p0.a, android.view.MenuItem
    public final p0.a setContentDescription(CharSequence charSequence) {
        this.f31214r = charSequence;
        this.f31211o.p(false);
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final p0.a setTooltipText(CharSequence charSequence) {
        this.f31215s = charSequence;
        this.f31211o.p(false);
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c8, int i11) {
        if (this.k == c8 && this.f31208l == i11) {
            return this;
        }
        this.k = Character.toLowerCase(c8);
        this.f31208l = KeyEvent.normalizeMetaState(i11);
        this.f31211o.p(false);
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c8, int i11) {
        if (this.f31206i == c8 && this.f31207j == i11) {
            return this;
        }
        this.f31206i = c8;
        this.f31207j = KeyEvent.normalizeMetaState(i11);
        this.f31211o.p(false);
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setShortcut(char c8, char c11, int i11, int i12) {
        this.f31206i = c8;
        this.f31207j = KeyEvent.normalizeMetaState(i11);
        this.k = Character.toLowerCase(c11);
        this.f31208l = KeyEvent.normalizeMetaState(i12);
        this.f31211o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i11) {
        this.f31209m = null;
        this.f31210n = i11;
        this.f31220x = true;
        this.f31211o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i11) {
        setTitle(this.f31211o.f31173b.getString(i11));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i11) {
        int i12;
        k kVar = this.f31211o;
        Context context = kVar.f31173b;
        View viewInflate = LayoutInflater.from(context).inflate(i11, (ViewGroup) new LinearLayout(context), false);
        this.A = viewInflate;
        this.B = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i12 = this.f31199b) > 0) {
            viewInflate.setId(i12);
        }
        kVar.f31182l = true;
        kVar.p(true);
        return this;
    }
}

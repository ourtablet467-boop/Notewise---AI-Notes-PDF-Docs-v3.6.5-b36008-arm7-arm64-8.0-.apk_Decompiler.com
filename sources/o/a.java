package o;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f31098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f31099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Intent f31100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char f31101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char f31103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f31104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f31105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f31106j;
    public CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f31107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f31108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public PorterDuff.Mode f31109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f31110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f31111p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f31112q;

    @Override // p0.a
    public final n a() {
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p0.a
    public final p0.a b(n nVar) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f31105i;
        if (drawable != null && (this.f31110o || this.f31111p)) {
            this.f31105i = drawable;
            Drawable drawableMutate = drawable.mutate();
            this.f31105i = drawableMutate;
            if (this.f31110o) {
                drawableMutate.setTintList(this.f31108m);
            }
            if (this.f31111p) {
                this.f31105i.setTintMode(this.f31109n);
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p0.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f31104h;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f31103g;
    }

    @Override // p0.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.k;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f31105i;
    }

    @Override // p0.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f31108m;
    }

    @Override // p0.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f31109n;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f31100d;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p0.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f31102f;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f31101e;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f31098b;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f31099c;
        return charSequence != null ? charSequence : this.f31098b;
    }

    @Override // p0.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f31107l;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f31112q & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f31112q & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f31112q & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f31112q & 8) == 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c8) {
        this.f31103g = Character.toLowerCase(c8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z5) {
        this.f31112q = (z5 ? 1 : 0) | (this.f31112q & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z5) {
        this.f31112q = (z5 ? 2 : 0) | (this.f31112q & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z5) {
        this.f31112q = (z5 ? 16 : 0) | (this.f31112q & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f31105i = drawable;
        c();
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f31108m = colorStateList;
        this.f31110o = true;
        c();
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f31109n = mode;
        this.f31111p = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f31100d = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c8) {
        this.f31101e = c8;
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c8, char c11) {
        this.f31101e = c8;
        this.f31103g = Character.toLowerCase(c11);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i11) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i11) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f31098b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f31099c = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f31107l = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z5) {
        int i11 = 8;
        int i12 = this.f31112q & 8;
        if (z5) {
            i11 = 0;
        }
        this.f31112q = i12 | i11;
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c8, int i11) {
        this.f31103g = Character.toLowerCase(c8);
        this.f31104h = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final p0.a setContentDescription(CharSequence charSequence) {
        this.k = charSequence;
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c8, int i11) {
        this.f31101e = c8;
        this.f31102f = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i11) {
        this.f31098b = this.f31106j.getResources().getString(i11);
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final p0.a setTooltipText(CharSequence charSequence) {
        this.f31107l = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i11) {
        this.f31105i = this.f31106j.getDrawable(i11);
        c();
        return this;
    }

    @Override // p0.a, android.view.MenuItem
    public final MenuItem setShortcut(char c8, char c11, int i11, int i12) {
        this.f31101e = c8;
        this.f31102f = KeyEvent.normalizeMetaState(i11);
        this.f31103g = Character.toLowerCase(c11);
        this.f31104h = KeyEvent.normalizeMetaState(i12);
        return this;
    }
}

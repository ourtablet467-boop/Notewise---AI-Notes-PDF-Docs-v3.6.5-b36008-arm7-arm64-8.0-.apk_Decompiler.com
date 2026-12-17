package o;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class z extends com.google.android.gms.internal.p000firebaseauthapi.n implements Menu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f31244d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public z(Context context, k kVar) {
        super(context);
        if (kVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f31244d = kVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return i(this.f31244d.a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i11, int i12, int i13, ComponentName componentName, Intent[] intentArr, Intent intent, int i14, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f31244d.addIntentOptions(i11, i12, i13, componentName, intentArr, intent, i14, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i15 = 0; i15 < length; i15++) {
                menuItemArr[i15] = i(menuItemArr2[i15]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f31244d.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        w.k kVar = (w.k) this.f5423c;
        if (kVar != null) {
            kVar.clear();
        }
        this.f31244d.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f31244d.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i11) {
        return i(this.f31244d.findItem(i11));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i11) {
        return i(this.f31244d.getItem(i11));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f31244d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i11, KeyEvent keyEvent) {
        return this.f31244d.isShortcutKey(i11, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i11, int i12) {
        return this.f31244d.performIdentifierAction(i11, i12);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i11, KeyEvent keyEvent, int i12) {
        return this.f31244d.performShortcut(i11, keyEvent, i12);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i11) {
        if (((w.k) this.f5423c) != null) {
            int i12 = 0;
            while (true) {
                w.k kVar = (w.k) this.f5423c;
                if (i12 >= kVar.f43706d) {
                    break;
                }
                if (((p0.a) kVar.g(i12)).getGroupId() == i11) {
                    ((w.k) this.f5423c).i(i12);
                    i12--;
                }
                i12++;
            }
        }
        this.f31244d.removeGroup(i11);
    }

    @Override // android.view.Menu
    public final void removeItem(int i11) {
        if (((w.k) this.f5423c) != null) {
            int i12 = 0;
            while (true) {
                w.k kVar = (w.k) this.f5423c;
                if (i12 >= kVar.f43706d) {
                    break;
                }
                if (((p0.a) kVar.g(i12)).getItemId() == i11) {
                    ((w.k) this.f5423c).i(i12);
                    break;
                }
                i12++;
            }
        }
        this.f31244d.removeItem(i11);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i11, boolean z5, boolean z11) {
        this.f31244d.setGroupCheckable(i11, z5, z11);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i11, boolean z5) {
        this.f31244d.setGroupEnabled(i11, z5);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i11, boolean z5) {
        this.f31244d.setGroupVisible(i11, z5);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z5) {
        this.f31244d.setQwertyMode(z5);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f31244d.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11) {
        return this.f31244d.addSubMenu(i11);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11) {
        return i(this.f31244d.add(i11));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        return this.f31244d.addSubMenu(i11, i12, i13, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11, int i12, int i13, CharSequence charSequence) {
        return i(this.f31244d.a(i11, i12, i13, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11, int i12, int i13, int i14) {
        return this.f31244d.addSubMenu(i11, i12, i13, i14);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11, int i12, int i13, int i14) {
        return i(this.f31244d.add(i11, i12, i13, i14));
    }
}

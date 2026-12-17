package o;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class k implements Menu {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f31172z = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f31173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Resources f31174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f31177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f31178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f31179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f31180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f31181j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f31182l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f31184n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f31185o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f31186p;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public m f31193w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f31195y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f31183m = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f31187q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f31188r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f31189s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f31190t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f31191u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final CopyOnWriteArrayList f31192v = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f31194x = false;

    public k(Context context) {
        boolean zU;
        boolean z5 = false;
        this.f31173b = context;
        Resources resources = context.getResources();
        this.f31174c = resources;
        this.f31178g = new ArrayList();
        this.f31179h = new ArrayList();
        this.f31180i = true;
        this.f31181j = new ArrayList();
        this.k = new ArrayList();
        this.f31182l = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                zU = g6.e.u(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zU = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zU) {
                z5 = true;
            }
        }
        this.f31176e = z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m a(int i11, int i12, int i13, CharSequence charSequence) {
        int i14;
        int i15 = ((-65536) & i13) >> 16;
        if (i15 < 0 || i15 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i16 = (f31172z[i15] << 16) | (65535 & i13);
        m mVar = new m(this, i11, i12, i13, i16, charSequence, this.f31183m);
        ArrayList arrayList = this.f31178g;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((m) arrayList.get(size)).f31202e <= i16) {
                i14 = size + 1;
                arrayList.add(i14, mVar);
                p(true);
                return mVar;
            }
        }
        i14 = 0;
        arrayList.add(i14, mVar);
        p(true);
        return mVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i11, int i12, int i13, ComponentName componentName, Intent[] intentArr, Intent intent, int i14, MenuItem[] menuItemArr) {
        int i15;
        PackageManager packageManager = this.f31173b.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i14 & 1) == 0) {
            removeGroup(i11);
        }
        for (int i16 = 0; i16 < size; i16++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i16);
            int i17 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i17 < 0 ? intent : intentArr[i17]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            m mVarA = a(i11, i12, i13, resolveInfo.loadLabel(packageManager));
            mVarA.setIcon(resolveInfo.loadIcon(packageManager));
            mVarA.f31205h = intent2;
            if (menuItemArr != null && (i15 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i15] = mVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(w wVar, Context context) {
        this.f31192v.add(new WeakReference(wVar));
        wVar.d(context, this);
        this.f31182l = true;
    }

    public final void c(boolean z5) {
        if (this.f31190t) {
            return;
        }
        this.f31190t = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f31192v;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                wVar.c(this, z5);
            }
        }
        this.f31190t = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        m mVar = this.f31193w;
        if (mVar != null) {
            d(mVar);
        }
        this.f31178g.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f31185o = null;
        this.f31184n = null;
        this.f31186p = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(m mVar) {
        w wVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f31192v;
        boolean zM = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f31193w == mVar) {
            w();
            Iterator it = copyOnWriteArrayList.iterator();
            loop0: do {
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    WeakReference weakReference = (WeakReference) it.next();
                    wVar = (w) weakReference.get();
                    if (wVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    }
                }
                zM = wVar.m(mVar);
            } while (!zM);
            v();
            if (zM) {
                this.f31193w = null;
            }
        }
        return zM;
    }

    public boolean e(k kVar, MenuItem menuItem) {
        i iVar = this.f31177f;
        return iVar != null && iVar.g(kVar, menuItem);
    }

    public boolean f(m mVar) {
        w wVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f31192v;
        boolean zJ = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        Iterator it = copyOnWriteArrayList.iterator();
        loop0: do {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                WeakReference weakReference = (WeakReference) it.next();
                wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            zJ = wVar.j(mVar);
        } while (!zJ);
        v();
        if (zJ) {
            this.f31193w = mVar;
        }
        return zJ;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i11) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f31178g;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            m mVar = (m) arrayList.get(i12);
            if (mVar.f31199b == i11) {
                return mVar;
            }
            if (mVar.hasSubMenu() && (menuItemFindItem = mVar.f31212p.findItem(i11)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final m g(int i11, KeyEvent keyEvent) {
        ArrayList arrayList = this.f31191u;
        arrayList.clear();
        h(arrayList, i11, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (m) arrayList.get(0);
        }
        boolean zN = n();
        for (int i12 = 0; i12 < size; i12++) {
            m mVar = (m) arrayList.get(i12);
            char c8 = zN ? mVar.k : mVar.f31206i;
            char[] cArr = keyData.meta;
            if (c8 != cArr[0] || (metaState & 2) != 0) {
                if (c8 != cArr[2] || (metaState & 2) == 0) {
                    if (!zN || c8 != '\b' || i11 != 67) {
                    }
                }
            }
            return mVar;
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i11) {
        return (MenuItem) this.f31178g.get(i11);
    }

    public final void h(List list, int i11, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i11 == 67) {
            ArrayList arrayList = this.f31178g;
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                m mVar = (m) arrayList.get(i12);
                if (mVar.hasSubMenu()) {
                    mVar.f31212p.h(list, i11, keyEvent);
                }
                char c8 = zN ? mVar.k : mVar.f31206i;
                if ((modifiers & 69647) == ((zN ? mVar.f31208l : mVar.f31207j) & 69647) && c8 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c8 == cArr[0] || c8 == cArr[2] || (zN && c8 == '\b' && i11 == 67)) && mVar.isEnabled()) {
                        list.add(mVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (!this.f31195y) {
            ArrayList arrayList = this.f31178g;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!((m) arrayList.get(i11)).isVisible()) {
                }
            }
            return false;
        }
        return true;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.f31182l) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f31192v;
            boolean zE = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                w wVar = (w) weakReference.get();
                if (wVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zE |= wVar.e();
                }
            }
            ArrayList arrayList = this.f31181j;
            ArrayList arrayList2 = this.k;
            if (zE) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListL.size();
                for (int i11 = 0; i11 < size; i11++) {
                    m mVar = (m) arrayListL.get(i11);
                    if ((mVar.f31221y & 32) == 32) {
                        arrayList.add(mVar);
                    } else {
                        arrayList2.add(mVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.f31182l = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i11, KeyEvent keyEvent) {
        return g(i11, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public k k() {
        return this;
    }

    public final ArrayList l() {
        boolean z5 = this.f31180i;
        ArrayList arrayList = this.f31179h;
        if (!z5) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f31178g;
        int size = arrayList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            m mVar = (m) arrayList2.get(i11);
            if (mVar.isVisible()) {
                arrayList.add(mVar);
            }
        }
        this.f31180i = false;
        this.f31182l = true;
        return arrayList;
    }

    public boolean m() {
        return this.f31194x;
    }

    public boolean n() {
        return this.f31175d;
    }

    public boolean o() {
        return this.f31176e;
    }

    public void p(boolean z5) {
        if (this.f31187q) {
            this.f31188r = true;
            if (z5) {
                this.f31189s = true;
            }
            return;
        }
        if (z5) {
            this.f31180i = true;
            this.f31182l = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f31192v;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            w wVar = (w) weakReference.get();
            if (wVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                wVar.b(z5);
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i11, int i12) {
        return q(findItem(i11), null, i12);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i11, KeyEvent keyEvent, int i12) {
        m mVarG = g(i11, keyEvent);
        boolean zQ = mVarG != null ? q(mVarG, null, i12) : false;
        if ((i12 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0123 A[PHI: r1
      0x0123: PHI (r1v9 boolean) = (r1v8 boolean), (r1v8 boolean), (r1v7 boolean), (r1v11 boolean) binds: [B:74:0x011c, B:75:0x011e, B:44:0x0095, B:36:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x0119 A[EDGE_INSN: B:83:0x0119->B:72:0x0119 BREAK  A[LOOP:0: B:63:0x00ef->B:84:?, LOOP_LABEL: LOOP:0: B:63:0x00ef->B:84:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:0: B:63:0x00ef->B:84:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x010a A[SYNTHETIC] */
    public final boolean q(MenuItem menuItem, w wVar, int i11) {
        n nVar;
        boolean zExpandActionView;
        n nVar2;
        boolean z5;
        c0 c0Var;
        CopyOnWriteArrayList copyOnWriteArrayList;
        Iterator it;
        WeakReference weakReference;
        w wVar2;
        m mVar = (m) menuItem;
        boolean zF = false;
        if (mVar == null || !mVar.isEnabled()) {
            return false;
        }
        k kVar = mVar.f31211o;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = mVar.f31213q;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(mVar)) && !kVar.e(kVar, mVar)) {
            Intent intent = mVar.f31205h;
            if (intent != null) {
                try {
                    kVar.f31173b.startActivity(intent);
                } catch (ActivityNotFoundException unused) {
                    nVar = mVar.B;
                    if (nVar != null) {
                    }
                    zExpandActionView = false;
                    nVar2 = mVar.B;
                    if (nVar2 == null) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (mVar.e()) {
                        zExpandActionView |= mVar.expandActionView();
                        if (zExpandActionView) {
                            c(true);
                        }
                    } else {
                        if (mVar.hasSubMenu()) {
                        }
                        if ((i11 & 4) == 0) {
                            c(false);
                        }
                        if (!mVar.hasSubMenu()) {
                            c0 c0Var2 = new c0(this.f31173b, this, mVar);
                            mVar.f31212p = c0Var2;
                            c0Var2.setHeaderTitle(mVar.f31203f);
                        }
                        c0Var = mVar.f31212p;
                        if (z5) {
                            nVar2.f31224b.onPrepareSubMenu(c0Var);
                        }
                        copyOnWriteArrayList = this.f31192v;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (wVar != null) {
                                zF = wVar.f(c0Var);
                            }
                            it = copyOnWriteArrayList.iterator();
                            loop0: while (true) {
                                while (true) {
                                    if (!it.hasNext()) {
                                        break loop0;
                                    }
                                    weakReference = (WeakReference) it.next();
                                    wVar2 = (w) weakReference.get();
                                    if (wVar2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zF) {
                                        zF = wVar2.f(c0Var);
                                    }
                                }
                            }
                        }
                        zExpandActionView |= zF;
                        if (!zExpandActionView) {
                            c(true);
                        }
                    }
                    return zExpandActionView;
                }
            } else {
                nVar = mVar.B;
                if (nVar != null || !nVar.f31224b.onPerformDefaultAction()) {
                    zExpandActionView = false;
                }
            }
            nVar2 = mVar.B;
            if (nVar2 == null && nVar2.f31224b.hasSubMenu()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVar.e()) {
                zExpandActionView |= mVar.expandActionView();
                if (zExpandActionView) {
                    c(true);
                }
            } else if (!mVar.hasSubMenu() || z5) {
                if ((i11 & 4) == 0) {
                    c(false);
                }
                if (!mVar.hasSubMenu()) {
                    c0 c0Var3 = new c0(this.f31173b, this, mVar);
                    mVar.f31212p = c0Var3;
                    c0Var3.setHeaderTitle(mVar.f31203f);
                }
                c0Var = mVar.f31212p;
                if (z5) {
                    nVar2.f31224b.onPrepareSubMenu(c0Var);
                }
                copyOnWriteArrayList = this.f31192v;
                if (!copyOnWriteArrayList.isEmpty()) {
                    if (wVar != null) {
                        zF = wVar.f(c0Var);
                    }
                    it = copyOnWriteArrayList.iterator();
                    loop0: while (true) {
                        while (true) {
                            if (!it.hasNext()) {
                                break loop0;
                                break loop0;
                            }
                            weakReference = (WeakReference) it.next();
                            wVar2 = (w) weakReference.get();
                            if (wVar2 == null) {
                                copyOnWriteArrayList.remove(weakReference);
                            } else if (!zF) {
                                zF = wVar2.f(c0Var);
                            }
                        }
                    }
                }
                zExpandActionView |= zF;
                if (!zExpandActionView) {
                    c(true);
                }
            } else if ((i11 & 1) == 0) {
                c(true);
            }
            return zExpandActionView;
        }
        zExpandActionView = true;
        nVar2 = mVar.B;
        if (nVar2 == null) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (mVar.e()) {
            zExpandActionView |= mVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else {
            if (mVar.hasSubMenu()) {
            }
            if ((i11 & 4) == 0) {
                c(false);
            }
            if (!mVar.hasSubMenu()) {
                c0 c0Var4 = new c0(this.f31173b, this, mVar);
                mVar.f31212p = c0Var4;
                c0Var4.setHeaderTitle(mVar.f31203f);
            }
            c0Var = mVar.f31212p;
            if (z5) {
                nVar2.f31224b.onPrepareSubMenu(c0Var);
            }
            copyOnWriteArrayList = this.f31192v;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (wVar != null) {
                    zF = wVar.f(c0Var);
                }
                it = copyOnWriteArrayList.iterator();
                loop0: while (true) {
                    while (true) {
                        if (!it.hasNext()) {
                            break loop0;
                            break loop0;
                        }
                        weakReference = (WeakReference) it.next();
                        wVar2 = (w) weakReference.get();
                        if (wVar2 == null) {
                            copyOnWriteArrayList.remove(weakReference);
                        } else if (!zF) {
                            zF = wVar2.f(c0Var);
                        }
                    }
                }
            }
            zExpandActionView |= zF;
            if (!zExpandActionView) {
                c(true);
            }
        }
        return zExpandActionView;
    }

    public final void r(w wVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f31192v;
        while (true) {
            for (WeakReference weakReference : copyOnWriteArrayList) {
                w wVar2 = (w) weakReference.get();
                if (wVar2 != null && wVar2 != wVar) {
                }
                copyOnWriteArrayList.remove(weakReference);
            }
            return;
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i11) {
        ArrayList arrayList = this.f31178g;
        int size = arrayList.size();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                i13 = -1;
                break;
            } else if (((m) arrayList.get(i13)).f31200c == i11) {
                break;
            } else {
                i13++;
            }
        }
        if (i13 >= 0) {
            int size2 = arrayList.size() - i13;
            while (true) {
                int i14 = i12 + 1;
                if (i12 >= size2 || ((m) arrayList.get(i13)).f31200c != i11) {
                    break;
                }
                if (i13 >= 0) {
                    if (i13 < arrayList.size()) {
                        arrayList.remove(i13);
                    }
                }
                i12 = i14;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i11) {
        ArrayList arrayList = this.f31178g;
        int size = arrayList.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = -1;
                break;
            } else if (((m) arrayList.get(i12)).f31199b == i11) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            if (i12 >= arrayList.size()) {
                return;
            }
            arrayList.remove(i12);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f31178g.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = getItem(i11);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((c0) item.getSubMenu()).s(bundle);
            }
        }
        int i12 = bundle.getInt("android:menu:expandedactionview");
        if (i12 > 0 && (menuItemFindItem = findItem(i12)) != null) {
            menuItemFindItem.expandActionView();
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i11, boolean z5, boolean z11) {
        ArrayList arrayList = this.f31178g;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            m mVar = (m) arrayList.get(i12);
            if (mVar.f31200c == i11) {
                mVar.f31221y = (mVar.f31221y & (-5)) | (z11 ? 4 : 0);
                mVar.setCheckable(z5);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z5) {
        this.f31194x = z5;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i11, boolean z5) {
        ArrayList arrayList = this.f31178g;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            m mVar = (m) arrayList.get(i12);
            if (mVar.f31200c == i11) {
                mVar.setEnabled(z5);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i11, boolean z5) {
        ArrayList arrayList = this.f31178g;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            m mVar = (m) arrayList.get(i12);
            if (mVar.f31200c == i11) {
                int i13 = mVar.f31221y;
                int i14 = (i13 & (-9)) | (z5 ? 0 : 8);
                mVar.f31221y = i14;
                if (i13 != i14) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z5) {
        this.f31175d = z5;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f31178g.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f31178g.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = getItem(i11);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((c0) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i11, CharSequence charSequence, int i12, Drawable drawable, View view) {
        if (view != null) {
            this.f31186p = view;
            this.f31184n = null;
            this.f31185o = null;
        } else {
            if (i11 > 0) {
                this.f31184n = this.f31174c.getText(i11);
            } else if (charSequence != null) {
                this.f31184n = charSequence;
            }
            if (i12 > 0) {
                this.f31185o = this.f31173b.getDrawable(i12);
            } else if (drawable != null) {
                this.f31185o = drawable;
            }
            this.f31186p = null;
        }
        p(false);
    }

    public final void v() {
        this.f31187q = false;
        if (this.f31188r) {
            this.f31188r = false;
            p(this.f31189s);
        }
    }

    public final void w() {
        if (!this.f31187q) {
            this.f31187q = true;
            this.f31188r = false;
            this.f31189s = false;
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11) {
        return a(0, 0, 0, this.f31174c.getString(i11));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11) {
        return addSubMenu(0, 0, 0, this.f31174c.getString(i11));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11, int i12, int i13, CharSequence charSequence) {
        return a(i11, i12, i13, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i11, int i12, int i13, CharSequence charSequence) {
        m mVarA = a(i11, i12, i13, charSequence);
        c0 c0Var = new c0(this.f31173b, this, mVarA);
        mVarA.f31212p = c0Var;
        c0Var.setHeaderTitle(mVarA.f31203f);
        return c0Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i11, int i12, int i13, int i14) {
        return a(i11, i12, i13, this.f31174c.getString(i14));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i11, int i12, int i13, int i14) {
        return addSubMenu(i11, i12, i13, this.f31174c.getString(i14));
    }
}

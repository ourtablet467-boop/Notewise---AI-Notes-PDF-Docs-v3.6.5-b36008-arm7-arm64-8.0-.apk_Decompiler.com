package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import o.m;
import o.n;
import o.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ h E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f29539a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29548j;
    public CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f29549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f29550m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f29551n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29552o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f29553p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f29554q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f29555r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f29556s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f29557t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f29558u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f29559v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f29560w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f29561x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f29562y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public n f29563z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29540b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29541c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29542d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29543e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29544f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29545g = true;

    public g(h hVar, Menu menu) {
        this.E = hVar;
        this.f29539a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.f29568c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void b(MenuItem menuItem) {
        h hVar = this.E;
        Context context = hVar.f29568c;
        boolean z5 = false;
        menuItem.setChecked(this.f29556s).setVisible(this.f29557t).setEnabled(this.f29558u).setCheckable(this.f29555r >= 1).setTitleCondensed(this.f29549l).setIcon(this.f29550m);
        int i11 = this.f29559v;
        if (i11 >= 0) {
            menuItem.setShowAsAction(i11);
        }
        if (this.f29562y != null) {
            if (context.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (hVar.f29569d == null) {
                hVar.f29569d = h.a(context);
            }
            Object obj = hVar.f29569d;
            String str = this.f29562y;
            f fVar = new f();
            fVar.f29537a = obj;
            Class<?> cls = obj.getClass();
            try {
                fVar.f29538b = cls.getMethod(str, f.f29536c);
                menuItem.setOnMenuItemClickListener(fVar);
            } catch (Exception e10) {
                StringBuilder sbO = df.f.o("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbO.append(cls.getName());
                InflateException inflateException = new InflateException(sbO.toString());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }
        if (this.f29555r >= 2) {
            if (menuItem instanceof m) {
                m mVar = (m) menuItem;
                mVar.f31221y = (mVar.f31221y & (-5)) | 4;
            } else if (menuItem instanceof r) {
                r rVar = (r) menuItem;
                p0.a aVar = rVar.f31230d;
                try {
                    if (rVar.f31231e == null) {
                        rVar.f31231e = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    rVar.f31231e.invoke(aVar, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        String str2 = this.f29561x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, h.f29564e, hVar.f29566a));
            z5 = true;
        }
        int i12 = this.f29560w;
        if (i12 > 0 && !z5) {
            menuItem.setActionView(i12);
        }
        n nVar = this.f29563z;
        if (nVar != null && (menuItem instanceof p0.a)) {
            ((p0.a) menuItem).b(nVar);
        }
        CharSequence charSequence = this.A;
        boolean z11 = menuItem instanceof p0.a;
        if (z11) {
            ((p0.a) menuItem).setContentDescription(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z11) {
            ((p0.a) menuItem).setTooltipText(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c8 = this.f29551n;
        int i13 = this.f29552o;
        if (z11) {
            ((p0.a) menuItem).setAlphabeticShortcut(c8, i13);
        } else {
            menuItem.setAlphabeticShortcut(c8, i13);
        }
        char c11 = this.f29553p;
        int i14 = this.f29554q;
        if (z11) {
            ((p0.a) menuItem).setNumericShortcut(c11, i14);
        } else {
            menuItem.setNumericShortcut(c11, i14);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z11) {
                ((p0.a) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z11) {
                ((p0.a) menuItem).setIconTintList(colorStateList);
                return;
            }
            menuItem.setIconTintList(colorStateList);
        }
    }
}

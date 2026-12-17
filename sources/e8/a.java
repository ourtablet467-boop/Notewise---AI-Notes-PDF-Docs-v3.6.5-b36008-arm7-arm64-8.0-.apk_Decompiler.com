package e8;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.l;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.b2;
import com.huawei.hms.network.embedded.p9;
import m7.m;
import o7.k;
import v7.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17946b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f17949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17950f;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17955l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f17959p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Resources.Theme f17960q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f17961r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f17963t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f17947c = k.f31712e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f17948d = l.f4518d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17951g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17952h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17953i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m7.e f17954j = h8.c.f22147b;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m7.i f17956m = new m7.i();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i8.c f17957n = new i8.c(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Class f17958o = Object.class;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f17962s = true;

    public static boolean i(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    public a a(a aVar) {
        if (this.f17961r) {
            return clone().a(aVar);
        }
        int i11 = aVar.f17946b;
        if (i(aVar.f17946b, 1048576)) {
            this.f17963t = aVar.f17963t;
        }
        if (i(aVar.f17946b, 4)) {
            this.f17947c = aVar.f17947c;
        }
        if (i(aVar.f17946b, 8)) {
            this.f17948d = aVar.f17948d;
        }
        if (i(aVar.f17946b, 16)) {
            this.f17946b &= -33;
        }
        if (i(aVar.f17946b, 32)) {
            this.f17946b &= -17;
        }
        if (i(aVar.f17946b, 64)) {
            this.f17949e = aVar.f17949e;
            this.f17950f = 0;
            this.f17946b &= -129;
        }
        if (i(aVar.f17946b, 128)) {
            this.f17950f = aVar.f17950f;
            this.f17949e = null;
            this.f17946b &= -65;
        }
        if (i(aVar.f17946b, 256)) {
            this.f17951g = aVar.f17951g;
        }
        if (i(aVar.f17946b, 512)) {
            this.f17953i = aVar.f17953i;
            this.f17952h = aVar.f17952h;
        }
        if (i(aVar.f17946b, 1024)) {
            this.f17954j = aVar.f17954j;
        }
        if (i(aVar.f17946b, p9.b.k)) {
            this.f17958o = aVar.f17958o;
        }
        if (i(aVar.f17946b, 8192)) {
            this.f17955l = 0;
            this.f17946b &= -16385;
        }
        if (i(aVar.f17946b, 16384)) {
            this.f17955l = aVar.f17955l;
            this.f17946b &= -8193;
        }
        if (i(aVar.f17946b, b2.f11821e)) {
            this.f17960q = aVar.f17960q;
        }
        if (i(aVar.f17946b, 131072)) {
            this.k = aVar.k;
        }
        if (i(aVar.f17946b, ModuleCopy.f10510b)) {
            this.f17957n.putAll(aVar.f17957n);
            this.f17962s = aVar.f17962s;
        }
        this.f17946b |= aVar.f17946b;
        this.f17956m.f28567b.h(aVar.f17956m.f28567b);
        q();
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // 
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            m7.i iVar = new m7.i();
            aVar.f17956m = iVar;
            iVar.f28567b.h(this.f17956m.f28567b);
            i8.c cVar = new i8.c(0);
            aVar.f17957n = cVar;
            cVar.putAll(this.f17957n);
            aVar.f17959p = false;
            aVar.f17961r = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final a d(Class cls) {
        if (this.f17961r) {
            return clone().d(cls);
        }
        this.f17958o = cls;
        this.f17946b |= p9.b.k;
        q();
        return this;
    }

    public final a e(k kVar) {
        if (this.f17961r) {
            return clone().e(kVar);
        }
        this.f17947c = kVar;
        this.f17946b |= 4;
        q();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return h((a) obj);
        }
        return false;
    }

    public final a f(v7.l lVar) {
        return r(v7.l.f42344g, lVar);
    }

    public final a g(int i11) {
        if (this.f17961r) {
            return clone().g(i11);
        }
        this.f17955l = i11;
        this.f17946b = (this.f17946b | 16384) & (-8193);
        q();
        return this;
    }

    public final boolean h(a aVar) {
        aVar.getClass();
        if (Float.compare(1.0f, 1.0f) == 0) {
            char[] cArr = i8.l.f23179a;
            if (this.f17950f == aVar.f17950f && i8.l.b(this.f17949e, aVar.f17949e) && this.f17955l == aVar.f17955l && this.f17951g == aVar.f17951g && this.f17952h == aVar.f17952h && this.f17953i == aVar.f17953i && this.k == aVar.k && this.f17947c.equals(aVar.f17947c) && this.f17948d == aVar.f17948d && this.f17956m.equals(aVar.f17956m) && this.f17957n.equals(aVar.f17957n) && this.f17958o.equals(aVar.f17958o) && this.f17954j.equals(aVar.f17954j) && i8.l.b(this.f17960q, aVar.f17960q)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        char[] cArr = i8.l.f23179a;
        return i8.l.h(i8.l.h(i8.l.h(i8.l.h(i8.l.h(i8.l.h(i8.l.h(i8.l.g(0, i8.l.g(0, i8.l.g(1, i8.l.g(this.k ? 1 : 0, i8.l.g(this.f17953i, i8.l.g(this.f17952h, i8.l.g(this.f17951g ? 1 : 0, i8.l.h(i8.l.g(this.f17955l, i8.l.h(i8.l.g(this.f17950f, i8.l.h(i8.l.g(0, i8.l.g(Float.floatToIntBits(1.0f), 17)), null)), this.f17949e)), null)))))))), this.f17947c), this.f17948d), this.f17956m), this.f17957n), this.f17958o), this.f17954j), this.f17960q);
    }

    public final a j(v7.l lVar, v7.d dVar) {
        if (this.f17961r) {
            return clone().j(lVar, dVar);
        }
        f(lVar);
        return w(dVar, false);
    }

    public final a l(int i11, int i12) {
        if (this.f17961r) {
            return clone().l(i11, i12);
        }
        this.f17953i = i11;
        this.f17952h = i12;
        this.f17946b |= 512;
        q();
        return this;
    }

    public final a m(int i11) {
        if (this.f17961r) {
            return clone().m(i11);
        }
        this.f17950f = i11;
        int i12 = this.f17946b | 128;
        this.f17949e = null;
        this.f17946b = i12 & (-65);
        q();
        return this;
    }

    public final a n(Drawable drawable) {
        if (this.f17961r) {
            return clone().n(drawable);
        }
        this.f17949e = drawable;
        int i11 = this.f17946b | 64;
        this.f17950f = 0;
        this.f17946b = i11 & (-129);
        q();
        return this;
    }

    public final a o() {
        if (this.f17961r) {
            return clone().o();
        }
        this.f17948d = l.f4519e;
        this.f17946b |= 8;
        q();
        return this;
    }

    public final a p(m7.h hVar) {
        if (this.f17961r) {
            return clone().p(hVar);
        }
        this.f17956m.f28567b.remove(hVar);
        q();
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void q() {
        if (this.f17959p) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final a r(m7.h hVar, Object obj) {
        if (this.f17961r) {
            return clone().r(hVar, obj);
        }
        i8.f.b(hVar);
        i8.f.b(obj);
        this.f17956m.f28567b.put(hVar, obj);
        q();
        return this;
    }

    public final a s(m7.e eVar) {
        if (this.f17961r) {
            return clone().s(eVar);
        }
        this.f17954j = eVar;
        this.f17946b |= 1024;
        q();
        return this;
    }

    public final a t(boolean z5) {
        if (this.f17961r) {
            return clone().t(true);
        }
        this.f17951g = !z5;
        this.f17946b |= 256;
        q();
        return this;
    }

    public final a u(Resources.Theme theme) {
        if (this.f17961r) {
            return clone().u(theme);
        }
        this.f17960q = theme;
        if (theme != null) {
            this.f17946b |= b2.f11821e;
            return r(x7.f.f45104b, theme);
        }
        this.f17946b &= -32769;
        return p(x7.f.f45104b);
    }

    public final a v(Class cls, m mVar, boolean z5) {
        if (this.f17961r) {
            return clone().v(cls, mVar, z5);
        }
        i8.f.b(mVar);
        this.f17957n.put(cls, mVar);
        int i11 = this.f17946b;
        this.f17946b = 67584 | i11;
        this.f17962s = false;
        if (z5) {
            this.f17946b = i11 | 198656;
            this.k = true;
        }
        q();
        return this;
    }

    public final a w(m mVar, boolean z5) {
        if (this.f17961r) {
            return clone().w(mVar, z5);
        }
        r rVar = new r(mVar, z5);
        v(Bitmap.class, mVar, z5);
        v(Drawable.class, rVar, z5);
        v(BitmapDrawable.class, rVar, z5);
        v(z7.b.class, new z7.c(mVar), z5);
        q();
        return this;
    }

    public final a x(v7.l lVar, v7.d dVar) {
        if (this.f17961r) {
            return clone().x(lVar, dVar);
        }
        f(lVar);
        return w(dVar, true);
    }

    public final a y() {
        if (this.f17961r) {
            return clone().y();
        }
        this.f17963t = true;
        this.f17946b |= 1048576;
        q();
        return this;
    }
}

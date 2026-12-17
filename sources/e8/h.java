package e8;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.j;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import ko.p;
import o7.k;
import o7.y;
import oa.vb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements c, f8.e {
    public static final boolean B = Log.isLoggable("GlideRequest", 2);
    public int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j8.e f17977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f17979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f17980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f17982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f17983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f17984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f17985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f17986j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f17987l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f8.f f17988m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f17989n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g8.d f17990o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Executor f17991p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public y f17992q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p f17993r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile o7.l f17994s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Drawable f17995t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f17996u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f17997v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17998w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f17999x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f18000y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RuntimeException f18001z;

    public h(Context context, j jVar, Object obj, Object obj2, Class cls, a aVar, int i11, int i12, l lVar, f8.f fVar, f fVar2, ArrayList arrayList, d dVar, o7.l lVar2, g8.d dVar2, Executor executor) {
        if (B) {
            String.valueOf(hashCode());
        }
        this.f17977a = new j8.e();
        this.f17978b = obj;
        this.f17981e = context;
        this.f17982f = jVar;
        this.f17983g = obj2;
        this.f17984h = cls;
        this.f17985i = aVar;
        this.f17986j = i11;
        this.k = i12;
        this.f17987l = lVar;
        this.f17988m = fVar;
        this.f17979c = fVar2;
        this.f17989n = arrayList;
        this.f17980d = dVar;
        this.f17994s = lVar2;
        this.f17990o = dVar2;
        this.f17991p = executor;
        this.A = 1;
        if (this.f18001z == null && ((Map) jVar.f4512h.f26186c).containsKey(com.bumptech.glide.e.class)) {
            this.f18001z = new RuntimeException("Glide request origin trace");
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f17978b) {
            z5 = this.A == 4;
        }
        return z5;
    }

    @Override // e8.c
    public final boolean b(c cVar) {
        int i11;
        int i12;
        Object obj;
        Class cls;
        a aVar;
        l lVar;
        int size;
        int i13;
        int i14;
        Object obj2;
        Class cls2;
        a aVar2;
        l lVar2;
        int size2;
        boolean zEquals;
        boolean zH;
        if (!(cVar instanceof h)) {
            return false;
        }
        synchronized (this.f17978b) {
            try {
                i11 = this.f17986j;
                i12 = this.k;
                obj = this.f17983g;
                cls = this.f17984h;
                aVar = this.f17985i;
                lVar = this.f17987l;
                List list = this.f17989n;
                size = list != null ? list.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        h hVar = (h) cVar;
        synchronized (hVar.f17978b) {
            try {
                i13 = hVar.f17986j;
                i14 = hVar.k;
                obj2 = hVar.f17983g;
                cls2 = hVar.f17984h;
                aVar2 = hVar.f17985i;
                lVar2 = hVar.f17987l;
                List list2 = hVar.f17989n;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (i11 == i13 && i12 == i14) {
            char[] cArr = i8.l.f23179a;
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2)) {
                if (aVar == null) {
                    zH = aVar2 == null;
                } else {
                    zH = aVar.h(aVar2);
                }
                if (zH && lVar == lVar2 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final void c() {
        synchronized (this.f17978b) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // e8.c
    public final void clear() {
        synchronized (this.f17978b) {
            try {
                if (this.f18000y) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f17977a.a();
                if (this.A == 6) {
                    return;
                }
                d();
                y yVar = this.f17992q;
                if (yVar != null) {
                    this.f17992q = null;
                } else {
                    yVar = null;
                }
                d dVar = this.f17980d;
                if (dVar == null || dVar.k(this)) {
                    this.f17988m.k(e());
                }
                this.A = 6;
                if (yVar != null) {
                    this.f17994s.getClass();
                    o7.l.e(yVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void d() {
        if (this.f18000y) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f17977a.a();
        this.f17988m.b(this);
        p pVar = this.f17993r;
        if (pVar != null) {
            synchronized (((o7.l) pVar.f26616e)) {
                try {
                    ((o7.p) pVar.f26614c).h((h) pVar.f26615d);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f17993r = null;
        }
    }

    public final Drawable e() {
        int i11;
        if (this.f17996u == null) {
            a aVar = this.f17985i;
            Drawable drawable = aVar.f17949e;
            this.f17996u = drawable;
            if (drawable == null && (i11 = aVar.f17950f) > 0) {
                Resources.Theme theme = aVar.f17960q;
                Context context = this.f17981e;
                if (theme == null) {
                    theme = context.getTheme();
                }
                this.f17996u = vb.a(context, context, i11, theme);
            }
        }
        return this.f17996u;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean f() {
        boolean z5;
        synchronized (this.f17978b) {
            z5 = this.A == 6;
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void g(GlideException glideException, int i11) {
        boolean zA;
        boolean z5;
        Drawable drawableE;
        this.f17977a.a();
        synchronized (this.f17978b) {
            try {
                glideException.getClass();
                int i12 = this.f17982f.f4513i;
                if (i12 <= i11) {
                    Objects.toString(this.f17983g);
                    if (i12 <= 4) {
                        ArrayList arrayList = new ArrayList();
                        GlideException.a(glideException, arrayList);
                        int size = arrayList.size();
                        int i13 = 0;
                        while (i13 < size) {
                            int i14 = i13 + 1;
                            i13 = i14;
                        }
                    }
                }
                this.f17993r = null;
                this.A = 5;
                d dVar = this.f17980d;
                if (dVar != null) {
                    dVar.d(this);
                }
                boolean z11 = true;
                this.f18000y = true;
                try {
                    List<f> list = this.f17989n;
                    if (list != null) {
                        zA = false;
                        for (f fVar : list) {
                            d dVar2 = this.f17980d;
                            if (dVar2 != null) {
                                dVar2.getRoot().a();
                            }
                            zA |= fVar.a(glideException);
                        }
                    } else {
                        zA = false;
                    }
                    f fVar2 = this.f17979c;
                    if (fVar2 == null) {
                        z5 = false;
                    } else {
                        d dVar3 = this.f17980d;
                        if (dVar3 != null) {
                            dVar3.getRoot().a();
                        }
                        if (fVar2.a(glideException)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (!(z5 | zA)) {
                        d dVar4 = this.f17980d;
                        if (dVar4 != null && !dVar4.e(this)) {
                            z11 = false;
                        }
                        if (z11) {
                            if (this.f17983g == null) {
                                a aVar = this.f17985i;
                                if (this.f17997v == null) {
                                    aVar.getClass();
                                    this.f17997v = null;
                                    int i15 = aVar.f17955l;
                                    if (i15 > 0) {
                                        Context context = this.f17981e;
                                        Resources.Theme theme = aVar.f17960q;
                                        if (theme == null) {
                                            theme = context.getTheme();
                                        }
                                        this.f17997v = vb.a(context, context, i15, theme);
                                    }
                                }
                                drawableE = this.f17997v;
                            } else {
                                drawableE = null;
                            }
                            if (drawableE == null) {
                                if (this.f17995t == null) {
                                    this.f17985i.getClass();
                                    this.f17995t = null;
                                }
                                drawableE = this.f17995t;
                            }
                            if (drawableE == null) {
                                drawableE = e();
                            }
                            this.f17988m.g(drawableE);
                        }
                    }
                } finally {
                    this.f18000y = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // e8.c
    public final void h() {
        synchronized (this.f17978b) {
            try {
                if (this.f18000y) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f17977a.a();
                int i11 = i8.h.f23172a;
                SystemClock.elapsedRealtimeNanos();
                if (this.f17983g == null) {
                    if (i8.l.i(this.f17986j, this.k)) {
                        this.f17998w = this.f17986j;
                        this.f17999x = this.k;
                    }
                    a aVar = this.f17985i;
                    if (this.f17997v == null) {
                        aVar.getClass();
                        this.f17997v = null;
                        int i12 = aVar.f17955l;
                        if (i12 > 0) {
                            Context context = this.f17981e;
                            Resources.Theme theme = aVar.f17960q;
                            if (theme == null) {
                                theme = context.getTheme();
                            }
                            this.f17997v = vb.a(context, context, i12, theme);
                        }
                    }
                    g(new GlideException("Received null model"), this.f17997v == null ? 5 : 3);
                    return;
                }
                int i13 = this.A;
                if (i13 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i13 == 4) {
                    i(this.f17992q, 5, false);
                    return;
                }
                List<f> list = this.f17989n;
                if (list != null) {
                    for (f fVar : list) {
                    }
                }
                this.A = 3;
                if (i8.l.i(this.f17986j, this.k)) {
                    l(this.f17986j, this.k);
                } else {
                    this.f17988m.e(this);
                }
                int i14 = this.A;
                if (i14 == 2 || i14 == 3) {
                    d dVar = this.f17980d;
                    if (dVar == null || dVar.e(this)) {
                        this.f17988m.i(e());
                    }
                }
                if (B) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void i(y yVar, int i11, boolean z5) {
        this.f17977a.a();
        y yVar2 = null;
        try {
            synchronized (this.f17978b) {
                try {
                    this.f17993r = null;
                    if (yVar == null) {
                        g(new GlideException("Expected to receive a Resource<R> with an object of " + this.f17984h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = yVar.get();
                    try {
                        if (obj == null || !this.f17984h.isAssignableFrom(obj.getClass())) {
                            this.f17992q = null;
                            StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                            sb2.append(this.f17984h);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(yVar);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            g(new GlideException(sb2.toString()), 5);
                        } else {
                            d dVar = this.f17980d;
                            if (dVar == null || dVar.g(this)) {
                                k(yVar, obj, i11);
                                return;
                            } else {
                                this.f17992q = null;
                                this.A = 4;
                            }
                        }
                        this.f17994s.getClass();
                        o7.l.e(yVar);
                    } catch (Throwable th2) {
                        yVar2 = yVar;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (yVar2 != null) {
                this.f17994s.getClass();
                o7.l.e(yVar2);
            }
            throw th4;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean isRunning() {
        boolean z5;
        synchronized (this.f17978b) {
            int i11 = this.A;
            z5 = i11 == 2 || i11 == 3;
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean j() {
        boolean z5;
        synchronized (this.f17978b) {
            z5 = this.A == 4;
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void k(y yVar, Object obj, int i11) {
        boolean zF;
        d dVar = this.f17980d;
        if (dVar != null) {
            dVar.getRoot().a();
        }
        this.A = 4;
        this.f17992q = yVar;
        if (this.f17982f.f4513i <= 3) {
            Objects.toString(this.f17983g);
            int i12 = i8.h.f23172a;
            SystemClock.elapsedRealtimeNanos();
        }
        if (dVar != null) {
            dVar.i(this);
        }
        boolean z5 = true;
        this.f18000y = true;
        try {
            List list = this.f17989n;
            f8.f fVar = this.f17988m;
            if (list != null) {
                Iterator it = list.iterator();
                zF = false;
                while (it.hasNext()) {
                    zF |= ((f) it.next()).f(obj, fVar);
                }
            } else {
                zF = false;
            }
            f fVar2 = this.f17979c;
            if (fVar2 == null || !fVar2.f(obj, fVar)) {
                z5 = false;
            }
            if (!(z5 | zF)) {
                fVar.h(obj, this.f17990o.b(i11));
            }
            this.f18000y = false;
        } catch (Throwable th2) {
            this.f18000y = false;
            throw th2;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l(int i11, int i12) {
        Object obj;
        h hVar = this;
        int iRound = i11;
        hVar.f17977a.a();
        Object obj2 = hVar.f17978b;
        synchronized (obj2) {
            try {
                try {
                    boolean z5 = B;
                    if (z5) {
                        int i13 = i8.h.f23172a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (hVar.A == 3) {
                        hVar.A = 2;
                        hVar.f17985i.getClass();
                        if (iRound != Integer.MIN_VALUE) {
                            iRound = Math.round(iRound * 1.0f);
                        }
                        hVar.f17998w = iRound;
                        hVar.f17999x = i12 == Integer.MIN_VALUE ? i12 : Math.round(1.0f * i12);
                        if (z5) {
                            int i14 = i8.h.f23172a;
                            SystemClock.elapsedRealtimeNanos();
                        }
                        o7.l lVar = hVar.f17994s;
                        try {
                            j jVar = hVar.f17982f;
                            Object obj3 = hVar.f17983g;
                            a aVar = hVar.f17985i;
                            try {
                                m7.e eVar = aVar.f17954j;
                                int i15 = hVar.f17998w;
                                try {
                                    int i16 = hVar.f17999x;
                                    Class cls = aVar.f17958o;
                                    try {
                                        Class cls2 = hVar.f17984h;
                                        l lVar2 = hVar.f17987l;
                                        try {
                                            k kVar = aVar.f17947c;
                                            i8.c cVar = aVar.f17957n;
                                            try {
                                                boolean z11 = aVar.k;
                                                boolean z12 = aVar.f17962s;
                                                try {
                                                    m7.i iVar = aVar.f17956m;
                                                    boolean z13 = aVar.f17951g;
                                                    boolean z14 = aVar.f17963t;
                                                    Executor executor = hVar.f17991p;
                                                    Object obj4 = obj2;
                                                    try {
                                                        hVar.f17993r = lVar.a(jVar, obj3, eVar, i15, i16, cls, cls2, lVar2, kVar, cVar, z11, z12, iVar, z13, z14, hVar, executor);
                                                        if (hVar.A != 2) {
                                                            hVar.f17993r = null;
                                                        }
                                                        if (z5) {
                                                            int i17 = i8.h.f23172a;
                                                            SystemClock.elapsedRealtimeNanos();
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        obj = obj4;
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    obj = obj2;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                obj = obj2;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            obj = obj2;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        obj = obj2;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    obj = obj2;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                obj = obj2;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    obj = obj2;
                }
            } catch (Throwable th11) {
                th = th11;
                obj = hVar;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f17978b) {
            try {
                obj = this.f17983g;
                cls = this.f17984h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}

package w6;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f43999c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public gf.h f44001e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f43997a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f43998b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f44000d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f44002f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f44003g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f44004h = -1.0f;

    public d(List list) {
        b cVar;
        if (list.isEmpty()) {
            cVar = new v00.a(20);
        } else {
            cVar = list.size() == 1 ? new c(list) : new q7.e(list);
        }
        this.f43999c = cVar;
    }

    public final void a(a aVar) {
        this.f43997a.add(aVar);
    }

    public float b() {
        if (this.f44004h == -1.0f) {
            this.f44004h = this.f43999c.h();
        }
        return this.f44004h;
    }

    public final float c() {
        Interpolator interpolator;
        g7.a aVarC = this.f43999c.c();
        if (aVarC == null || aVarC.c() || (interpolator = aVarC.f20374d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(d());
    }

    public final float d() {
        if (!this.f43998b) {
            g7.a aVarC = this.f43999c.c();
            if (!aVarC.c()) {
                return (this.f44000d - aVarC.b()) / (aVarC.a() - aVarC.b());
            }
        }
        return 0.0f;
    }

    public Object e() {
        float fD = d();
        gf.h hVar = this.f44001e;
        b bVar = this.f43999c;
        if (hVar == null && bVar.b(fD) && !k()) {
            return this.f44002f;
        }
        g7.a aVarC = bVar.c();
        Interpolator interpolator = aVarC.f20375e;
        Interpolator interpolator2 = aVarC.f20376f;
        Object objF = (interpolator == null || interpolator2 == null) ? f(aVarC, c()) : g(aVarC, fD, interpolator.getInterpolation(fD), interpolator2.getInterpolation(fD));
        this.f44002f = objF;
        return objF;
    }

    public abstract Object f(g7.a aVar, float f10);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Object g(g7.a aVar, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void h() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f43997a;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i11)).b();
            i11++;
        }
    }

    public void i(float f10) {
        b bVar = this.f43999c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.f44003g == -1.0f) {
            this.f44003g = bVar.i();
        }
        float f11 = this.f44003g;
        if (f10 < f11) {
            if (f11 == -1.0f) {
                this.f44003g = bVar.i();
            }
            f10 = this.f44003g;
        } else if (f10 > b()) {
            f10 = b();
        }
        if (f10 == this.f44000d) {
            return;
        }
        this.f44000d = f10;
        if (bVar.d(f10)) {
            h();
        }
    }

    public final void j(gf.h hVar) {
        gf.h hVar2 = this.f44001e;
        if (hVar2 != null) {
            hVar2.getClass();
        }
        this.f44001e = hVar;
    }

    public boolean k() {
        return false;
    }
}

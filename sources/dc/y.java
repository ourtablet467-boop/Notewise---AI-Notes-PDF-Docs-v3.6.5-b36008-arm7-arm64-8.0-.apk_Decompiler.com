package dc;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f16838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f16841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f16844g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f16845h = new ArrayList();

    public y() {
        d(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f10) {
        float f11 = this.f16842e;
        if (f11 == f10) {
            return;
        }
        float f12 = ((f10 - f11) + 360.0f) % 360.0f;
        if (f12 > 180.0f) {
            return;
        }
        float f13 = this.f16840c;
        float f14 = this.f16841d;
        u uVar = new u(f13, f14, f13, f14);
        uVar.f16831f = this.f16842e;
        uVar.f16832g = f12;
        this.f16845h.add(new s(uVar));
        this.f16842e = f10;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f16844g;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((w) arrayList.get(i11)).a(matrix, path);
        }
    }

    public final void c(float f10, float f11) {
        v vVar = new v();
        vVar.f16833b = f10;
        vVar.f16834c = f11;
        this.f16844g.add(vVar);
        t tVar = new t(vVar, this.f16840c, this.f16841d);
        float fB = tVar.b() + 270.0f;
        float fB2 = tVar.b() + 270.0f;
        a(fB);
        this.f16845h.add(tVar);
        this.f16842e = fB2;
        this.f16840c = f10;
        this.f16841d = f11;
    }

    public final void d(float f10, float f11, float f12, float f13) {
        this.f16838a = f10;
        this.f16839b = f11;
        this.f16840c = f10;
        this.f16841d = f11;
        this.f16842e = f12;
        this.f16843f = (f12 + f13) % 360.0f;
        this.f16844g.clear();
        this.f16845h.clear();
    }
}

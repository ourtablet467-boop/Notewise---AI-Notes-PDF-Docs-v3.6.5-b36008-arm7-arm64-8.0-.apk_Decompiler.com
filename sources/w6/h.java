package w6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends j {
    @Override // w6.d
    public final Object f(g7.a aVar, float f10) {
        return Float.valueOf(m(aVar, f10));
    }

    public final float l() {
        return m(this.f43999c.c(), c());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final float m(g7.a aVar, float f10) {
        float f11;
        Object obj = aVar.f20372b;
        Object obj2 = aVar.f20372b;
        if (obj == null || aVar.f20373c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        gf.h hVar = this.f44001e;
        if (hVar != null) {
            f11 = f10;
            Float f12 = (Float) hVar.i(aVar.f20377g, aVar.f20378h.floatValue(), (Float) obj2, (Float) aVar.f20373c, f11, d(), this.f44000d);
            if (f12 != null) {
                return f12.floatValue();
            }
        } else {
            f11 = f10;
        }
        if (aVar.f20379i == -3987645.8f) {
            aVar.f20379i = ((Float) obj2).floatValue();
        }
        float f13 = aVar.f20379i;
        if (aVar.f20380j == -3987645.8f) {
            aVar.f20380j = ((Float) aVar.f20373c).floatValue();
        }
        return f7.g.f(f13, aVar.f20380j, f11);
    }
}

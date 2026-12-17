package ma;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f28779c;

    public /* synthetic */ k1(m0 m0Var, int i11) {
        this.f28778b = i11;
        this.f28779c = m0Var;
    }

    @Override // ma.h0
    public final g0 a(z zVar, j2 j2Var) {
        Type[] actualTypeArguments;
        int i11 = this.f28778b;
        m0 m0Var = this.f28779c;
        Type type = Object.class;
        switch (i11) {
            case 0:
                Type type2 = j2Var.f28770b;
                Class cls = j2Var.f28769a;
                if (!Collection.class.isAssignableFrom(cls)) {
                    return null;
                }
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                t0.k(Collection.class.isAssignableFrom(cls));
                Type typeK = t0.K(type2, cls, t0.J(type2, cls, Collection.class), new HashMap());
                return new j1(new h2(zVar.a(new j2(typeK instanceof ParameterizedType ? ((ParameterizedType) typeK).getActualTypeArguments()[0] : Object.class)), 4), m0Var.a(j2Var, false));
            default:
                Type type3 = j2Var.f28770b;
                Class cls2 = j2Var.f28769a;
                if (!Map.class.isAssignableFrom(cls2)) {
                    return null;
                }
                if (Properties.class.isAssignableFrom(cls2)) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    t0.k(Map.class.isAssignableFrom(cls2));
                    Type typeK2 = t0.K(type3, cls2, t0.J(type3, cls2, Map.class), new HashMap());
                    actualTypeArguments = typeK2 instanceof ParameterizedType ? ((ParameterizedType) typeK2).getActualTypeArguments() : new Type[]{type, type};
                }
                Type type4 = actualTypeArguments[0];
                return new m1(this, new h2((type4 == Boolean.TYPE || type4 == Boolean.class) ? b2.f28690c : zVar.a(new j2(type4)), 4), new h2(zVar.a(new j2(actualTypeArguments[1])), 4), m0Var.a(j2Var, false));
        }
    }
}

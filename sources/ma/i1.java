package ma;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i1 implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28756b;

    public /* synthetic */ i1(int i11) {
        this.f28756b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ma.h0
    public final g0 a(z zVar, j2 j2Var) {
        Type genericComponentType;
        switch (this.f28756b) {
            case 0:
                Type type = j2Var.f28770b;
                if (!(type instanceof GenericArrayType)) {
                    if (type instanceof Class) {
                        Class cls = (Class) type;
                        if (cls.isArray()) {
                            genericComponentType = cls.getComponentType();
                        }
                    }
                    return null;
                }
                genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                return new j1(zVar.a(new j2(genericComponentType)), t0.b(genericComponentType));
            case 1:
                if (j2Var.f28769a == Date.class) {
                    return new j1();
                }
                return null;
            case 2:
                Class superclass = j2Var.f28769a;
                if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                    return null;
                }
                if (!superclass.isEnum()) {
                    superclass = superclass.getSuperclass();
                }
                return new m1(superclass);
            case 3:
                throw new AssertionError("Factory should not be used");
            case 4:
                if (j2Var.f28769a == java.sql.Date.class) {
                    return new g2(0);
                }
                return null;
            case 5:
                if (j2Var.f28769a == Time.class) {
                    return new g2(1);
                }
                return null;
            default:
                if (j2Var.f28769a == Timestamp.class) {
                    return new h2(zVar.a(new j2(Date.class)), 0);
                }
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String toString() {
        switch (this.f28756b) {
            case 1:
                return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
            default:
                return super.toString();
        }
    }
}

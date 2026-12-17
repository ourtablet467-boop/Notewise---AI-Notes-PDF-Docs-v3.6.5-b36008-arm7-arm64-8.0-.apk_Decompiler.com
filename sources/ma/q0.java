package ma;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements ParameterizedType, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f29034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f29035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Type[] f29036d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public q0(Type type, Class cls, Type... typeArr) {
        Objects.requireNonNull(cls);
        if (type == null && !Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
            throw new IllegalArgumentException("Must specify owner type for ".concat(String.valueOf(cls)));
        }
        this.f29034b = type == null ? null : t0.v(type);
        this.f29035c = t0.v(cls);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f29036d = typeArr2;
        int length = typeArr2.length;
        for (int i11 = 0; i11 < length; i11++) {
            Objects.requireNonNull(this.f29036d[i11]);
            t0.H(this.f29036d[i11]);
            Type[] typeArr3 = this.f29036d;
            typeArr3[i11] = t0.v(typeArr3[i11]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && t0.I(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f29036d.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f29034b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f29035c;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.f29036d) ^ this.f29035c.hashCode();
        Type type = this.f29034b;
        return iHashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f29036d;
        int length = typeArr.length;
        Type type = this.f29035c;
        if (length == 0) {
            return t0.o(type);
        }
        StringBuilder sb2 = new StringBuilder((length + 1) * 30);
        sb2.append(t0.o(type));
        sb2.append("<");
        sb2.append(t0.o(typeArr[0]));
        for (int i11 = 1; i11 < length; i11++) {
            sb2.append(", ");
            sb2.append(t0.o(typeArr[i11]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}

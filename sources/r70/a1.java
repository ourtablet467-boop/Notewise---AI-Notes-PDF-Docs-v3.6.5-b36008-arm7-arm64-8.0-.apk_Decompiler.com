package r70;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 implements ParameterizedType {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f37812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f37813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Type[] f37814d;

    public a1(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            c1.e(type3);
        }
        this.f37812b = type;
        this.f37813c = type2;
        this.f37814d = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && c1.f(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f37814d.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f37812b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f37813c;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.f37814d) ^ this.f37813c.hashCode();
        Type type = this.f37812b;
        return iHashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f37814d;
        int length = typeArr.length;
        Type type = this.f37813c;
        if (length == 0) {
            return c1.t(type);
        }
        StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
        sb2.append(c1.t(type));
        sb2.append("<");
        sb2.append(c1.t(typeArr[0]));
        for (int i11 = 1; i11 < typeArr.length; i11++) {
            sb2.append(", ");
            sb2.append(c1.t(typeArr[i11]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}

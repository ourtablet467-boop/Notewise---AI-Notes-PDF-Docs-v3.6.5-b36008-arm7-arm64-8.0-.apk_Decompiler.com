package ma;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements WildcardType, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f29051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f29052c;

    public s0(Type[] typeArr, Type[] typeArr2) {
        int length = typeArr2.length;
        boolean z5 = true;
        t0.k(length <= 1);
        t0.k(typeArr.length == 1);
        if (length != 1) {
            Objects.requireNonNull(typeArr[0]);
            t0.H(typeArr[0]);
            this.f29052c = null;
            this.f29051b = t0.v(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        t0.H(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            z5 = false;
        }
        t0.k(z5);
        this.f29052c = t0.v(typeArr2[0]);
        this.f29051b = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && t0.I(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f29052c;
        return type != null ? new Type[]{type} : t0.f29064a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f29051b};
    }

    public final int hashCode() {
        Type type = this.f29052c;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f29051b.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f29052c;
        if (type != null) {
            return "? super ".concat(String.valueOf(t0.o(type)));
        }
        Type type2 = this.f29051b;
        return type2 == Object.class ? "?" : "? extends ".concat(String.valueOf(t0.o(type2)));
    }
}

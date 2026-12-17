package r70;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 implements WildcardType {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f37825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f37826c;

    public b1(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            c1.e(typeArr[0]);
            this.f37826c = null;
            this.f37825b = typeArr[0];
            return;
        }
        typeArr2[0].getClass();
        c1.e(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            throw new IllegalArgumentException();
        }
        this.f37826c = typeArr2[0];
        this.f37825b = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && c1.f(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f37826c;
        return type != null ? new Type[]{type} : c1.f37829a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f37825b};
    }

    public final int hashCode() {
        Type type = this.f37826c;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f37825b.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f37826c;
        if (type != null) {
            return "? super " + c1.t(type);
        }
        Type type2 = this.f37825b;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + c1.t(type2);
    }
}

package r70;

import com.huawei.hms.network.embedded.i7;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 implements GenericArrayType {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f37963b;

    public z0(Type type) {
        this.f37963b = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && c1.f(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f37963b;
    }

    public final int hashCode() {
        return this.f37963b.hashCode();
    }

    public final String toString() {
        return c1.t(this.f37963b) + i7.f12444n;
    }
}

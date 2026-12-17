package ma;

import com.huawei.hms.network.embedded.i7;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements GenericArrayType, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f28866b;

    public p0(Type type) {
        Objects.requireNonNull(type);
        this.f28866b = t0.v(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && t0.I(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f28866b;
    }

    public final int hashCode() {
        return this.f28866b.hashCode();
    }

    public final String toString() {
        return String.valueOf(t0.o(this.f28866b)).concat(i7.f12444n);
    }
}

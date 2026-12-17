package ma;

import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f28769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f28770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28771c;

    public j2(Type type) {
        Objects.requireNonNull(type);
        Type typeV = t0.v(type);
        this.f28770b = typeV;
        this.f28769a = t0.b(typeV);
        this.f28771c = typeV.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j2) {
            if (t0.I(this.f28770b, ((j2) obj).f28770b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f28771c;
    }

    public final String toString() {
        return t0.o(this.f28770b);
    }
}

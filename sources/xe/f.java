package xe;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f45222b = new f(new HashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f45223a;

    public f(Set set) {
        this.f45223a = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        return this.f45223a.equals(((f) obj).f45223a);
    }

    public final int hashCode() {
        return this.f45223a.hashCode();
    }

    public final String toString() {
        return "FieldMask{mask=" + this.f45223a.toString() + "}";
    }
}

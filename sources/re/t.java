package re;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f38137a;

    public t(List list) {
        this.f38137a = list;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj != null && t.class == obj.getClass() && Objects.equals(this.f38137a, ((t) obj).f38137a));
    }

    public final int hashCode() {
        List list = this.f38137a;
        return z.d.e(2) + ((list != null ? list.hashCode() : 0) * 31);
    }
}

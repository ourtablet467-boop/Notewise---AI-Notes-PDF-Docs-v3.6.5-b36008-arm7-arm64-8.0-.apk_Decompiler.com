package s0;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f38488c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Objects.equals(this.f38486a, aVar.f38486a) && Objects.equals(this.f38487b, aVar.f38487b) && Objects.equals(this.f38488c, aVar.f38488c);
    }

    public final int hashCode() {
        return Objects.hash(this.f38486a, this.f38487b, this.f38488c);
    }
}

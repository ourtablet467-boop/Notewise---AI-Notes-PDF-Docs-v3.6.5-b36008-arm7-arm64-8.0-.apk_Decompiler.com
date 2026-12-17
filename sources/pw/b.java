package pw;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35841b;

    public b(int i11) {
        this.f35841b = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof b) && this.f35841b == ((b) obj).f35841b;
    }

    public final int hashCode() {
        return 1000003 ^ this.f35841b;
    }

    public final String toString() {
        return a2.b.g(this.f35841b, "}", new StringBuilder("HorizontalScrollInfo{slotIndex="));
    }
}

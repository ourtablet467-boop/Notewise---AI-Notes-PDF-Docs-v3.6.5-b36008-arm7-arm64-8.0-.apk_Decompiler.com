package o2;

import k2.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31342a;

    public b(int i11) {
        this.f31342a = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && this.f31342a == ((b) obj).f31342a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f31342a;
    }

    public final String toString() {
        return "Mp4AlternateGroup: " + this.f31342a;
    }
}

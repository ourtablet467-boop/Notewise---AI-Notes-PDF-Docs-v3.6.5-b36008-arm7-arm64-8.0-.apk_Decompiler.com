package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2785a;

    public f1(List list) {
        this.f2785a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        return this.f2785a.equals(((f1) ((h2) obj)).f2785a);
    }

    public final int hashCode() {
        return this.f2785a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f2785a + "}";
    }
}

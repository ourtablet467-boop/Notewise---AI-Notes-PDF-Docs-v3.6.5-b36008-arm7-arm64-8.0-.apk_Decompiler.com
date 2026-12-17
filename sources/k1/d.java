package k1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25438a;

    public d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f25438a = name;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        return Intrinsics.areEqual(this.f25438a, ((d) obj).f25438a);
    }

    public final int hashCode() {
        return this.f25438a.hashCode();
    }

    public final String toString() {
        return this.f25438a;
    }
}

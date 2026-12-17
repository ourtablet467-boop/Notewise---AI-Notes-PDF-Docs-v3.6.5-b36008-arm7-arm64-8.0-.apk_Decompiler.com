package u4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f40938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f40939c;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        u other = (u) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        int i11 = Intrinsics.areEqual(this.f40938b, other.f40938b) ? 2 : 0;
        if (Intrinsics.areEqual(this.f40939c, other.f40939c)) {
            i11++;
        }
        return i11;
    }
}

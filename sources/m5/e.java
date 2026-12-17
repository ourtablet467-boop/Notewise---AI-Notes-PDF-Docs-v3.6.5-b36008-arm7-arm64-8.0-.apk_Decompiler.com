package m5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28472e;

    public e(int i11, String from, int i12, String to2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        this.f28469b = i11;
        this.f28470c = i12;
        this.f28471d = from;
        this.f28472e = to2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        e other = (e) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        int i11 = this.f28469b - other.f28469b;
        if (i11 == 0) {
            i11 = this.f28470c - other.f28470c;
        }
        return i11;
    }
}

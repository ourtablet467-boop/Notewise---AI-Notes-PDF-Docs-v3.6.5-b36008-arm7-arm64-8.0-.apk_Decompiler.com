package j50;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements i, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f24852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24854c;

    public l(i sequence, int i11, int i12) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f24852a = sequence;
        this.f24853b = i11;
        this.f24854c = i12;
        if (i11 < 0) {
            throw new IllegalArgumentException(q.g(i11, "startIndex should be non-negative, but is ").toString());
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(q.g(i12, "endIndex should be non-negative, but is ").toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(a2.b.e(i12, "endIndex should be not less than startIndex, but was ", i11, " < ").toString());
        }
    }

    @Override // j50.d
    public final i a(int i11) {
        int i12 = this.f24854c;
        int i13 = this.f24853b;
        return i11 >= i12 - i13 ? this : new l(this.f24852a, i13, i11 + i13);
    }

    @Override // j50.d
    public final i b(int i11) {
        int i12 = this.f24854c;
        int i13 = this.f24853b;
        return i11 >= i12 - i13 ? e.f24835a : new l(this.f24852a, i13 + i11, i12);
    }

    @Override // j50.i
    public final Iterator iterator() {
        return new h(this);
    }
}

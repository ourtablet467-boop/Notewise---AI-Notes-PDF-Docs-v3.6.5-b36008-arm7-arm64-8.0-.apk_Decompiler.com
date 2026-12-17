package j50;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import u0.lb.gMKEqXwFUcyne;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements i, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f24833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24834c;

    @Override // j50.d
    public final i a(int i11) {
        switch (this.f24832a) {
            case 0:
                int i12 = this.f24834c;
                int i13 = i12 + i11;
                return i13 < 0 ? new c(this, i11, 1) : new l(this.f24833b, i12, i13);
            default:
                return i11 >= this.f24834c ? this : new c(this.f24833b, i11, 1);
        }
    }

    @Override // j50.d
    public final i b(int i11) {
        switch (this.f24832a) {
            case 0:
                int i12 = this.f24834c + i11;
                return i12 < 0 ? new c(this, i11, 0) : new c(this.f24833b, i12, 0);
            default:
                int i13 = this.f24834c;
                return i11 >= i13 ? e.f24835a : new l(this.f24833b, i11, i13);
        }
    }

    @Override // j50.i
    public final Iterator iterator() {
        switch (this.f24832a) {
            case 0:
                return new b(this);
            default:
                return new b(this, (byte) 0);
        }
    }

    public c(i sequence, int i11, int i12) {
        this.f24832a = i12;
        switch (i12) {
            case 1:
                Intrinsics.checkNotNullParameter(sequence, "sequence");
                this.f24833b = sequence;
                this.f24834c = i11;
                if (i11 >= 0) {
                    return;
                }
                throw new IllegalArgumentException((gMKEqXwFUcyne.hZr + i11 + '.').toString());
            default:
                Intrinsics.checkNotNullParameter(sequence, "sequence");
                this.f24833b = sequence;
                this.f24834c = i11;
                if (i11 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i11 + '.').toString());
        }
    }
}

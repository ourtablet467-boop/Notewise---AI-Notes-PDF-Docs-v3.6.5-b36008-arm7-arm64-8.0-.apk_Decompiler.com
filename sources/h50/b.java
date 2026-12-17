package h50;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import p40.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22033e;

    public b(char c8, char c11, int i11) {
        this.f22030b = i11;
        this.f22031c = c11;
        boolean z5 = false;
        if (i11 <= 0 ? Intrinsics.compare((int) c8, (int) c11) >= 0 : Intrinsics.compare((int) c8, (int) c11) <= 0) {
            z5 = true;
        }
        this.f22032d = z5;
        this.f22033e = z5 ? c8 : c11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22032d;
    }

    @Override // p40.l
    public final char nextChar() {
        int i11 = this.f22033e;
        if (i11 != this.f22031c) {
            this.f22033e = this.f22030b + i11;
        } else {
            if (!this.f22032d) {
                throw new NoSuchElementException();
            }
            this.f22032d = false;
        }
        return (char) i11;
    }
}

package h50;

import java.util.NoSuchElementException;
import p40.x;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22040e;

    public e(int i11, int i12, int i13) {
        this.f22037b = i13;
        this.f22038c = i12;
        boolean z5 = false;
        if (i13 <= 0 ? i11 >= i12 : i11 <= i12) {
            z5 = true;
        }
        this.f22039d = z5;
        this.f22040e = z5 ? i11 : i12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22039d;
    }

    @Override // p40.x
    public final int nextInt() {
        int i11 = this.f22040e;
        if (i11 != this.f22038c) {
            this.f22040e = this.f22037b + i11;
            return i11;
        }
        if (!this.f22039d) {
            throw new NoSuchElementException();
        }
        this.f22039d = false;
        return i11;
    }
}

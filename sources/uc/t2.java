package uc;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t2 extends e5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f41319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41320c;

    public t2(Object obj) {
        this.f41319b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f41320c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        if (this.f41320c) {
            throw new NoSuchElementException();
        }
        this.f41320c = true;
        return this.f41319b;
    }
}

package ia;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f23247c = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f23248b;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f23248b != f23247c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f23248b;
        Object obj2 = f23247c;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f23248b = obj2;
        return obj;
    }
}

package a20;

import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Iterable, Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w10.a f56b;

    public b(w10.a aVar) {
        this.f56b = aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f56b.close();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f56b.iterator();
    }
}

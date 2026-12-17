package a50;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f97b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f98c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f99d;

    public c(d dVar) {
        this.f99d = dVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f97b == null && !this.f98c) {
            String line = ((BufferedReader) this.f99d.f101b).readLine();
            this.f97b = line;
            if (line == null) {
                this.f98c = true;
            }
        }
        return this.f97b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f97b;
        this.f97b = null;
        Intrinsics.checkNotNull(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

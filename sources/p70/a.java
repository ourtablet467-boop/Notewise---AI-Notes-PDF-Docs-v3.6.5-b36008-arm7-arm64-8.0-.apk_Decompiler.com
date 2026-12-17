package p70;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.tensorflow.lite.a, Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.tensorflow.lite.a f34447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Closeable f34448c;

    public a(Object obj) {
        this.f34448c = (Closeable) obj;
        this.f34447b = (org.tensorflow.lite.a) obj;
    }

    @Override // org.tensorflow.lite.a
    public final long V() {
        return this.f34447b.V();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f34448c.close();
        } catch (IOException unused) {
        }
    }
}

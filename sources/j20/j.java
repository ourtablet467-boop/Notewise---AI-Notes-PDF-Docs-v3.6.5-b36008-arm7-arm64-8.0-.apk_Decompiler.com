package j20;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f24507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f24508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f24509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f24510d;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        try {
            this.f24508b.Y0(this.f24507a, this.f24510d.e());
            this.f24509c.c(this.f24508b, obj, obj2, this.f24510d);
            this.f24508b.w0();
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }
}

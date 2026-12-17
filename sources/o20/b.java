package o20;

import java.io.IOException;
import l60.i;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j20.e f31430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaType f31432d;

    public b(j20.e eVar, int i11, MediaType mediaType) {
        this.f31430b = eVar;
        this.f31431c = i11;
        this.f31432d = mediaType;
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        return this.f31431c;
    }

    @Override // okhttp3.RequestBody
    public final MediaType b() {
        return this.f31432d;
    }

    @Override // okhttp3.RequestBody
    public final void d(i iVar) throws IOException {
        this.f31430b.b(iVar.L0());
    }
}

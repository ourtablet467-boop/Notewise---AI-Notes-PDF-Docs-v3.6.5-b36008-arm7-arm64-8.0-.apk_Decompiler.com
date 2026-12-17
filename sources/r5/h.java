package r5;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import na.rc;
import o40.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements q5.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f37706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kb.d f37708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f37711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37712h;

    public h(Context context, String str, kb.d callback, boolean z5, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f37706b = context;
        this.f37707c = str;
        this.f37708d = callback;
        this.f37709e = z5;
        this.f37710f = z11;
        this.f37711g = rc.b(new okhttp3.internal.ws.a(this, 2));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l lVar = this.f37711g;
        if (lVar.a()) {
            ((g) lVar.getValue()).close();
        }
    }

    @Override // q5.c
    public final String getDatabaseName() {
        return this.f37707c;
    }

    @Override // q5.c
    public final q5.a k0() {
        return ((g) this.f37711g.getValue()).b(true);
    }

    @Override // q5.c
    public final void setWriteAheadLoggingEnabled(boolean z5) {
        l lVar = this.f37711g;
        if (lVar.a()) {
            ((g) lVar.getValue()).setWriteAheadLoggingEnabled(z5);
        }
        this.f37712h = z5;
    }
}

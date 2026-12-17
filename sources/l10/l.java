package l10;

import com.revenuecat.purchases.common.networking.Xf.jYGed;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f26921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f26922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f26924e;

    public l(m mVar, a aVar, a aVar2) {
        this.f26924e = mVar;
        this.f26921b = aVar;
        this.f26922c = aVar2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f26923d || this.f26924e.current() != this.f26922c) {
            m.f26926c.log(Level.FINE, jYGed.iECpN);
        } else {
            this.f26923d = true;
            m.f26927d.set(this.f26921b);
        }
    }
}

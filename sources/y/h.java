package y;

import com.google.android.gms.internal.mlkit_vision_digital_ink.hm;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f45771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f45772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f45773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f45774d;

    public final void a(Object obj) {
        this.f45774d = true;
        k kVar = this.f45772b;
        if (kVar != null && kVar.f45777c.j(obj)) {
            this.f45771a = null;
            this.f45772b = null;
            this.f45773c = null;
        }
    }

    public final void b() {
        this.f45774d = true;
        k kVar = this.f45772b;
        if (kVar != null && kVar.f45777c.cancel(true)) {
            this.f45771a = null;
            this.f45772b = null;
            this.f45773c = null;
        }
    }

    public final void c(Throwable th2) {
        this.f45774d = true;
        k kVar = this.f45772b;
        if (kVar != null && kVar.f45777c.k(th2)) {
            this.f45771a = null;
            this.f45772b = null;
            this.f45773c = null;
        }
    }

    public final void finalize() {
        m mVar;
        k kVar = this.f45772b;
        if (kVar != null) {
            j jVar = kVar.f45777c;
            if (!jVar.isDone()) {
                jVar.k(new hm("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f45771a, 6));
            }
        }
        if (!this.f45774d && (mVar = this.f45773c) != null) {
            mVar.j(null);
        }
    }
}

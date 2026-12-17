package zb;

import android.graphics.Typeface;
import oa.md;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends l0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ md f47845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f47846i;

    public b(d dVar, md mdVar) {
        this.f47846i = dVar;
        this.f47845h = mdVar;
    }

    @Override // l0.b
    public final void g(int i11) {
        this.f47846i.f47863n = true;
        this.f47845h.a(i11);
    }

    @Override // l0.b
    public final void h(Typeface typeface) {
        d dVar = this.f47846i;
        dVar.f47865p = Typeface.create(typeface, dVar.f47854d);
        dVar.f47863n = true;
        this.f47845h.b(dVar.f47865p, false);
    }
}

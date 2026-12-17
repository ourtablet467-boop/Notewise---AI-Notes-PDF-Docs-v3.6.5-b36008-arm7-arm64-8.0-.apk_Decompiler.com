package s7;

import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f39015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Resources f39016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f39017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f39019f;

    public e(Resources.Theme theme, Resources resources, f fVar, int i11) {
        this.f39015b = theme;
        this.f39016c = resources;
        this.f39017d = fVar;
        this.f39018e = i11;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        return this.f39017d.a();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        Object obj = this.f39019f;
        if (obj != null) {
            try {
                this.f39017d.d(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final int d() {
        return 1;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.l lVar, com.bumptech.glide.load.data.c cVar) {
        try {
            Object objC = this.f39017d.c(this.f39018e, this.f39015b, this.f39016c);
            this.f39019f = objC;
            cVar.f(objC);
        } catch (Resources.NotFoundException e10) {
            cVar.c(e10);
        }
    }
}

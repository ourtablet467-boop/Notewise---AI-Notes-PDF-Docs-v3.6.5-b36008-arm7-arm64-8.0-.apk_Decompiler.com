package s7;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v implements com.bumptech.glide.load.data.d, com.bumptech.glide.load.data.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f39048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u0.c f39049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.l f39051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.bumptech.glide.load.data.c f39052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f39053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f39054h;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public v(ArrayList arrayList, u0.c cVar) {
        this.f39049c = cVar;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f39048b = arrayList;
        this.f39050d = 0;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        return ((com.bumptech.glide.load.data.d) this.f39048b.get(0)).a();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        List list = this.f39053g;
        if (list != null) {
            this.f39049c.d(list);
        }
        this.f39053g = null;
        ArrayList arrayList = this.f39048b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((com.bumptech.glide.load.data.d) obj).b();
        }
    }

    @Override // com.bumptech.glide.load.data.c
    public final void c(Exception exc) {
        List list = this.f39053g;
        i8.f.c(list, "Argument must not be null");
        list.add(exc);
        g();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        this.f39054h = true;
        ArrayList arrayList = this.f39048b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((com.bumptech.glide.load.data.d) obj).cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final int d() {
        return ((com.bumptech.glide.load.data.d) this.f39048b.get(0)).d();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.l lVar, com.bumptech.glide.load.data.c cVar) {
        this.f39051e = lVar;
        this.f39052f = cVar;
        this.f39053g = (List) this.f39049c.j();
        ((com.bumptech.glide.load.data.d) this.f39048b.get(this.f39050d)).e(lVar, this);
        if (this.f39054h) {
            cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.c
    public final void f(Object obj) {
        if (obj != null) {
            this.f39052f.f(obj);
        } else {
            g();
        }
    }

    public final void g() {
        if (this.f39054h) {
            return;
        }
        if (this.f39050d < this.f39048b.size() - 1) {
            this.f39050d++;
            e(this.f39051e, this.f39052f);
        } else {
            i8.f.b(this.f39053g);
            this.f39052f.c(new GlideException("Fetch failed", new ArrayList(this.f39053g)));
        }
    }
}

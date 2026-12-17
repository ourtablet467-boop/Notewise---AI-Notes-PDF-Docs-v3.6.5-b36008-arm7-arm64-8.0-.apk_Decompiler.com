package z60;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w70.b f47543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w70.b f47544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w70.b f47545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f47546d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f47547e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f47548f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f47549g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f47550h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedList f47551i = new LinkedList();

    public h(w70.b bVar, w70.b bVar2) {
        this.f47543a = bVar;
        this.f47544b = bVar2;
    }

    public void a(int i11, h hVar) {
        this.f47551i.add(i11, hVar);
        hVar.getClass();
    }

    public void b(h hVar) {
        this.f47551i.add(hVar);
        hVar.getClass();
    }

    public abstract void c(w70.a aVar, float f10, float f11);

    public abstract int d();
}

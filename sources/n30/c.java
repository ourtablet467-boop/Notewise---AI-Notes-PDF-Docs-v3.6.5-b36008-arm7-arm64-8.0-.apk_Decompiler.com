package n30;

import s.f;
import u0.lb.gMKEqXwFUcyne;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f29755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f29756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f29757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f29758e;

    public c() {
        b bVar = b.f29753b;
        this.f29755b = bVar;
        a aVar = a.f29751b;
        this.f29756c = aVar;
        this.f29757d = bVar;
        this.f29758e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Object obj2 = b.f29753b;
        return obj2.equals(obj2) && this.f29755b.equals(cVar.f29755b) && this.f29756c.equals(cVar.f29756c) && this.f29757d.equals(cVar.f29757d) && this.f29758e.equals(cVar.f29758e);
    }

    public final int hashCode() {
        return this.f29758e.hashCode() + ((this.f29757d.hashCode() + ((this.f29756c.hashCode() + ((this.f29755b.hashCode() + (b.f29753b.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return getDescription();
    }

    @Override // n30.d
    public final String getDescription() {
        String description = this.f29755b.getDescription();
        String description2 = this.f29756c.getDescription();
        return f.q(k2.a.Y(gMKEqXwFUcyne.uHLeoOooJJbt, description, ",remoteParentNotSampled:", description2, ",localParentSampled:"), this.f29757d.getDescription(), ",localParentNotSampled:", this.f29758e.getDescription(), "}");
    }
}

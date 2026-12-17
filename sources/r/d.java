package r;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f37209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37210c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f37211d;

    public d(f fVar) {
        this.f37211d = fVar;
    }

    @Override // r.e
    public final void a(c cVar) {
        c cVar2 = this.f37209b;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f37208e;
            this.f37209b = cVar3;
            this.f37210c = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f37210c) {
            return this.f37211d.f37212b != null;
        }
        c cVar = this.f37209b;
        return (cVar == null || cVar.f37207d == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f37210c) {
            this.f37210c = false;
            this.f37209b = this.f37211d.f37212b;
        } else {
            c cVar = this.f37209b;
            this.f37209b = cVar != null ? cVar.f37207d : null;
        }
        return this.f37209b;
    }
}

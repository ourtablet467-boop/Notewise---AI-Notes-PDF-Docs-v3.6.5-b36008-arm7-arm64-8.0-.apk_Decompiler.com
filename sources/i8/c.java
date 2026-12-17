package i8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends w.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23164h;

    @Override // w.k, java.util.Map
    public final void clear() {
        this.f23164h = 0;
        super.clear();
    }

    @Override // w.k
    public final void h(w.e eVar) {
        this.f23164h = 0;
        super.h(eVar);
    }

    @Override // w.k, java.util.Map
    public final int hashCode() {
        if (this.f23164h == 0) {
            this.f23164h = super.hashCode();
        }
        return this.f23164h;
    }

    @Override // w.k
    public final Object i(int i11) {
        this.f23164h = 0;
        return super.i(i11);
    }

    @Override // w.k
    public final Object j(int i11, Object obj) {
        this.f23164h = 0;
        return super.j(i11, obj);
    }

    @Override // w.k, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f23164h = 0;
        return super.put(obj, obj2);
    }
}

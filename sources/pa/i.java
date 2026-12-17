package pa;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends oa.lg {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f34752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f34754e;

    public i(j jVar, int i11) {
        super(1, false);
        this.f34754e = jVar;
        Object obj = j.k;
        this.f34752c = jVar.b()[i11];
        this.f34753d = i11;
    }

    public final void a() {
        int i11 = this.f34753d;
        Object obj = this.f34752c;
        j jVar = this.f34754e;
        if (i11 != -1 && i11 < jVar.size()) {
            if (na.ue.a(obj, jVar.b()[this.f34753d])) {
                return;
            }
        }
        Object obj2 = j.k;
        this.f34753d = jVar.i(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f34752c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        j jVar = this.f34754e;
        Map mapE = jVar.e();
        if (mapE != null) {
            return mapE.get(this.f34752c);
        }
        a();
        int i11 = this.f34753d;
        if (i11 == -1) {
            return null;
        }
        return jVar.d()[i11];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        j jVar = this.f34754e;
        Map mapE = jVar.e();
        Object obj2 = this.f34752c;
        if (mapE != null) {
            return mapE.put(obj2, obj);
        }
        a();
        int i11 = this.f34753d;
        if (i11 == -1) {
            jVar.put(obj2, obj);
            return null;
        }
        Object obj3 = jVar.d()[i11];
        jVar.d()[this.f34753d] = obj;
        return obj3;
    }
}

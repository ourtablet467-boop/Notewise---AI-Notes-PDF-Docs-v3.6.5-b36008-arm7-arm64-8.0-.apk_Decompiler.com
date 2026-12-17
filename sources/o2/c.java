package o2;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kb.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f31344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f31345f;

    public c(int i11, long j11) {
        super(i11, 1);
        this.f31343d = j11;
        this.f31344e = new ArrayList();
        this.f31345f = new ArrayList();
    }

    public final c s(int i11) {
        ArrayList arrayList = this.f31345f;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            c cVar = (c) arrayList.get(i12);
            if (cVar.f26237c == i11) {
                return cVar;
            }
        }
        return null;
    }

    public final d t(int i11) {
        ArrayList arrayList = this.f31344e;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            d dVar = (d) arrayList.get(i12);
            if (dVar.f26237c == i11) {
                return dVar;
            }
        }
        return null;
    }

    @Override // kb.d
    public final String toString() {
        return kb.d.e(this.f26237c) + " leaves: " + Arrays.toString(this.f31344e.toArray()) + " containers: " + Arrays.toString(this.f31345f.toArray());
    }
}

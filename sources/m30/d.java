package m30;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import s3.NmQI.dkBqHxjtKjAwuU;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f28355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f28356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f28357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f28358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f28359f = new AtomicBoolean(false);

    public d(ArrayList arrayList) {
        int i11 = 0;
        this.f28358e = arrayList;
        this.f28355b = new ArrayList(arrayList.size());
        this.f28357d = new ArrayList(arrayList.size());
        this.f28356c = new ArrayList(arrayList.size());
        int size = arrayList.size();
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            j jVar = (j) obj;
            if (jVar.R()) {
                this.f28355b.add(jVar);
            }
            if (jVar instanceof d) {
                d dVar = (d) jVar;
                if (!dVar.f28356c.isEmpty()) {
                    this.f28356c.add(dVar);
                }
            }
            if (jVar.E0()) {
                this.f28357d.add(jVar);
            }
        }
    }

    @Override // m30.j
    public final boolean E0() {
        return !this.f28357d.isEmpty();
    }

    @Override // m30.j
    public final u20.b L() {
        ArrayList arrayList = this.f28358e;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            arrayList2.add(((j) obj).L());
        }
        return u20.b.d(arrayList2);
    }

    @Override // m30.j
    public final boolean R() {
        return !this.f28355b.isEmpty();
    }

    @Override // m30.j
    public final u20.b shutdown() {
        if (this.f28359f.getAndSet(true)) {
            return u20.b.f40805e;
        }
        ArrayList arrayList = this.f28358e;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            arrayList2.add(((j) obj).shutdown());
        }
        return u20.b.d(arrayList2);
    }

    public final String toString() {
        return "MultiSpanProcessor{spanProcessorsStart=" + this.f28355b + ", spanProcessorsEnding=" + this.f28356c + ", spanProcessorsEnd=" + this.f28357d + dkBqHxjtKjAwuU.odQ + this.f28358e + '}';
    }
}

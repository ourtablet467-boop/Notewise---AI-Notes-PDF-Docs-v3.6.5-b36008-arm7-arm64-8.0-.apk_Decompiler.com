package du;

import android.graphics.RectF;
import ay.d0;
import ay.e;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
import wt.b;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f17052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f17053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TreeSet f17054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f17055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public zt.a f17056f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(b bVar, e eVar, Collection collection) {
        if (bVar == null && (eVar == null || collection.isEmpty())) {
            throw new IllegalArgumentException("Invalid SketchBlockOrGroup");
        }
        this.f17053c = bVar;
        this.f17055e = eVar;
        if (collection instanceof TreeSet) {
            this.f17054d = (TreeSet) collection;
        } else {
            this.f17054d = collection != null ? new TreeSet(collection) : new TreeSet();
        }
        if (bVar != null) {
            this.f17052b = d0.m0(bVar.f44535c);
            this.f17056f = bVar.f44542j;
        } else {
            this.f17052b = new d0(eVar.f1825a, null);
            this.f17056f = ((a) this.f17054d.stream().max(Comparator.comparing(new bt.d0(17))).get()).f17056f;
        }
        d();
    }

    public static a b(b bVar) {
        return new a(bVar, null, new TreeSet());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static a c(e eVar, Collection collection) {
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("Invalid SketchBlockOrGroup");
        }
        return new a(null, eVar, collection);
    }

    public final RectF a(HashSet hashSet) {
        b bVar = this.f17053c;
        if (bVar != null) {
            return new RectF(bVar.f().f48068c);
        }
        e eVar = this.f17055e;
        if (eVar == null || hashSet.contains(eVar.f1825a)) {
            return new RectF();
        }
        hashSet.add(this.f17055e.f1825a);
        RectF rectF = new RectF();
        Iterator it = this.f17054d.iterator();
        while (it.hasNext()) {
            rectF.union(((a) it.next()).a(hashSet));
        }
        return rectF;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f17056f.compareTo(((a) obj).f17056f);
    }

    public final void d() {
        b bVar = this.f17053c;
        if (bVar != null) {
            this.f17056f = bVar.f44542j;
        } else {
            int i11 = 17;
            this.f17056f = (zt.a) this.f17054d.stream().max(Comparator.comparing(new bt.d0(i11))).map(new bt.d0(i11)).orElse(new zt.a("", 0, 0L));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f17052b.equals(((a) obj).f17052b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17052b.hashCode();
    }
}

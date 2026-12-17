package h00;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f21075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Collection f21076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Collection f21077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j4 f21079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21081h;

    public g4(List list, Collection collection, Collection collection2, j4 j4Var, boolean z5, boolean z11, boolean z12, int i11) {
        this.f21075b = list;
        tc.b.k(collection, "drainedSubstreams");
        this.f21076c = collection;
        this.f21079f = j4Var;
        this.f21077d = collection2;
        this.f21080g = z5;
        this.f21074a = z11;
        this.f21081h = z12;
        this.f21078e = i11;
        tc.b.p("passThrough should imply buffer is null", !z11 || list == null);
        tc.b.p("passThrough should imply winningSubstream != null", (z11 && j4Var == null) ? false : true);
        tc.b.p("passThrough should imply winningSubstream is drained", !z11 || (collection.size() == 1 && collection.contains(j4Var)) || (collection.size() == 0 && j4Var.f21143b));
        tc.b.p("cancelled should imply committed", (z5 && j4Var == null) ? false : true);
    }

    public final g4 a(j4 j4Var) {
        Collection collectionUnmodifiableCollection;
        tc.b.p("hedging frozen", !this.f21081h);
        tc.b.p("already committed", this.f21079f == null);
        Collection collection = this.f21077d;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(j4Var);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(j4Var);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new g4(this.f21075b, this.f21076c, collectionUnmodifiableCollection, this.f21079f, this.f21080g, this.f21074a, this.f21081h, this.f21078e + 1);
    }

    public final g4 b(j4 j4Var) {
        ArrayList arrayList = new ArrayList(this.f21077d);
        arrayList.remove(j4Var);
        return new g4(this.f21075b, this.f21076c, Collections.unmodifiableCollection(arrayList), this.f21079f, this.f21080g, this.f21074a, this.f21081h, this.f21078e);
    }

    public final g4 c(j4 j4Var, j4 j4Var2) {
        ArrayList arrayList = new ArrayList(this.f21077d);
        arrayList.remove(j4Var);
        arrayList.add(j4Var2);
        return new g4(this.f21075b, this.f21076c, Collections.unmodifiableCollection(arrayList), this.f21079f, this.f21080g, this.f21074a, this.f21081h, this.f21078e);
    }

    public final g4 d(j4 j4Var) {
        j4Var.f21143b = true;
        Collection collection = this.f21076c;
        if (!collection.contains(j4Var)) {
            return this;
        }
        ArrayList arrayList = new ArrayList(collection);
        arrayList.remove(j4Var);
        return new g4(this.f21075b, Collections.unmodifiableCollection(arrayList), this.f21077d, this.f21079f, this.f21080g, this.f21074a, this.f21081h, this.f21078e);
    }

    public final g4 e(j4 j4Var) {
        List list;
        tc.b.p("Already passThrough", !this.f21074a);
        boolean z5 = j4Var.f21143b;
        Collection collectionUnmodifiableCollection = this.f21076c;
        if (!z5) {
            if (collectionUnmodifiableCollection.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(j4Var);
            } else {
                ArrayList arrayList = new ArrayList(collectionUnmodifiableCollection);
                arrayList.add(j4Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection = collectionUnmodifiableCollection;
        j4 j4Var2 = this.f21079f;
        boolean z11 = j4Var2 != null;
        if (z11) {
            tc.b.p("Another RPC attempt has already committed", j4Var2 == j4Var);
            list = null;
        } else {
            list = this.f21075b;
        }
        return new g4(list, collection, this.f21077d, this.f21079f, this.f21080g, z11, this.f21081h, this.f21078e);
    }
}

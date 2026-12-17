package u9;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import na.tf;
import p9.e0;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends q9.a {
    public static final Parcelable.Creator<a> CREATOR = new c1(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f41024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f41025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f41026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f41027e;

    public a(ArrayList arrayList, boolean z5, String str, String str2) {
        e0.g(arrayList);
        this.f41024b = arrayList;
        this.f41025c = z5;
        this.f41026d = str;
        this.f41027e = str2;
    }

    public static a g(List list, boolean z5) {
        TreeSet treeSet = new TreeSet(d6.a.f16564d);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((l) it.next()).s());
        }
        return new a(new ArrayList(treeSet), z5, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof a)) {
            a aVar = (a) obj;
            return this.f41025c == aVar.f41025c && e0.k(this.f41024b, aVar.f41024b) && e0.k(this.f41026d, aVar.f41026d) && e0.k(this.f41027e, aVar.f41027e);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f41025c), this.f41024b, this.f41026d, this.f41027e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.k(parcel, 1, this.f41024b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f41025c ? 1 : 0);
        tf.h(parcel, 3, this.f41026d);
        tf.h(parcel, 4, this.f41027e);
        tf.n(iM, parcel);
    }
}

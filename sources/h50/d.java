package h50;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;
import kv.zBv.URuwyANFoMYWXf;
import oa.ub;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class d implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22036d;

    public d(int i11, int i12, int i13) {
        if (i13 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i13 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f22034b = i11;
        this.f22035c = ub.a(i11, i12, i13);
        this.f22036d = i13;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f22034b == dVar.f22034b && this.f22035c == dVar.f22035c && this.f22036d == dVar.f22036d;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f22034b * 31) + this.f22035c) * 31) + this.f22036d;
    }

    public boolean isEmpty() {
        int i11 = this.f22036d;
        int i12 = this.f22035c;
        int i13 = this.f22034b;
        if (i11 > 0) {
            return i13 > i12;
        }
        return i13 < i12;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this.f22034b, this.f22035c, this.f22036d);
    }

    public String toString() {
        StringBuilder sb2;
        int i11 = this.f22035c;
        int i12 = this.f22034b;
        int i13 = this.f22036d;
        if (i13 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append(URuwyANFoMYWXf.TiLlWEPMsFNV);
            sb2.append(i11);
            sb2.append(" step ");
            sb2.append(i13);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append(" downTo ");
            sb2.append(i11);
            sb2.append(" step ");
            sb2.append(-i13);
        }
        return sb2.toString();
    }
}

package we;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f44186e = new c(0, b.f44191e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f44187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f44189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f44190d;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public a(int i11, String str, ArrayList arrayList, c cVar) {
        this.f44187a = i11;
        if (str == null) {
            throw new NullPointerException("Null collectionGroup");
        }
        this.f44188b = str;
        this.f44189c = arrayList;
        if (cVar == null) {
            throw new NullPointerException("Null indexState");
        }
        this.f44190d = cVar;
    }

    public final d a() {
        ArrayList arrayList = this.f44189c;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            d dVar = (d) obj;
            if (z.d.b(dVar.f44199c, 3)) {
                return dVar;
            }
        }
        return null;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f44189c;
        int size = arrayList2.size();
        int i11 = 0;
        while (true) {
            while (i11 < size) {
                Object obj = arrayList2.get(i11);
                i11++;
                d dVar = (d) obj;
                if (!z.d.b(dVar.f44199c, 3)) {
                    arrayList.add(dVar);
                }
            }
            return arrayList;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f44187a == aVar.f44187a && this.f44188b.equals(aVar.f44188b) && this.f44189c.equals(aVar.f44189c) && this.f44190d.equals(aVar.f44190d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((this.f44187a ^ 1000003) * 1000003) ^ this.f44188b.hashCode()) * 1000003) ^ this.f44189c.hashCode()) * 1000003) ^ this.f44190d.hashCode();
    }

    public final String toString() {
        return "FieldIndex{indexId=" + this.f44187a + ", collectionGroup=" + this.f44188b + ", segments=" + this.f44189c + ", indexState=" + this.f44190d + "}";
    }
}

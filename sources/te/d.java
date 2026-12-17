package te;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f40280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f40282c;

    public d(int i11, List list) {
        this.f40280a = new ArrayList(list);
        this.f40281b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // te.j
    public final String a() {
        String str;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = this.f40280a;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        do {
            if (i12 >= size) {
                if (!e()) {
                    break;
                }
                int size2 = arrayList.size();
                while (i11 < size2) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    sb2.append(((j) obj2).a());
                }
                return sb2.toString();
            }
            obj = arrayList.get(i12);
            i12++;
        } while (!(((j) obj) instanceof d));
        int i13 = this.f40281b;
        if (i13 == 1) {
            str = "and";
        } else {
            if (i13 != 2) {
                throw null;
            }
            str = "or";
        }
        sb2.append(str.concat("("));
        sb2.append(TextUtils.join(",", arrayList));
        sb2.append(")");
        return sb2.toString();
    }

    @Override // te.j
    public final List b() {
        return Collections.unmodifiableList(this.f40280a);
    }

    @Override // te.j
    public final List c() {
        ArrayList arrayList = this.f40282c;
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        this.f40282c = new ArrayList();
        ArrayList arrayList2 = this.f40280a;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            this.f40282c.addAll(((j) obj).c());
        }
        return Collections.unmodifiableList(this.f40282c);
    }

    @Override // te.j
    public final boolean d(we.k kVar) {
        boolean zE = e();
        ArrayList arrayList = this.f40280a;
        if (zE) {
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                if (!((j) obj).d(kVar)) {
                    return false;
                }
            }
            return true;
        }
        int size2 = arrayList.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList.get(i12);
            i12++;
            if (((j) obj2).d(kVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        return this.f40281b == 1;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof d)) {
            d dVar = (d) obj;
            if (this.f40281b == dVar.f40281b && this.f40280a.equals(dVar.f40280a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f40280a.hashCode() + ((z.d.e(this.f40281b) + 1147) * 31);
    }

    public final String toString() {
        return a();
    }
}

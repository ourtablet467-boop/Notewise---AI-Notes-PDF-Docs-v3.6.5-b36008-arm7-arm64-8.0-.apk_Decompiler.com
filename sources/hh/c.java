package hh;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import g.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new i(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f22233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f22234c;

    public c(ArrayList arrayList, e eVar) {
        this.f22233b = arrayList;
        this.f22234c = eVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static c a(ArrayList arrayList, ArrayList arrayList2, Uri uri, int i11) {
        ArrayList arrayList3 = new ArrayList();
        e eVar = null;
        int i12 = 0;
        if (arrayList2 != null) {
            if (!(arrayList2.size() == arrayList.size())) {
                throw new IllegalArgumentException("Error: imageHashes and imageUris size mismatch.");
            }
            while (i12 < arrayList2.size()) {
                arrayList3.add(new d((Uri) arrayList.get(i12), (String) arrayList2.get(i12)));
                i12++;
            }
        } else {
            int size = arrayList.size();
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                arrayList3.add(new d((Uri) obj, null));
            }
        }
        if (uri != null) {
            eVar = new e(uri, i11);
        }
        return new c(arrayList3, eVar);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            e eVar2 = cVar.f22234c;
            List list = cVar.f22233b;
            List list2 = this.f22233b;
            if (list2 == null) {
                if (list == null) {
                    eVar = this.f22234c;
                    if (eVar == null) {
                        if (eVar2 == null) {
                        }
                    } else if (!eVar.equals(eVar2)) {
                    }
                    return true;
                }
            } else if (list2.equals(list)) {
                eVar = this.f22234c;
                if (eVar == null) {
                    if (eVar2 == null) {
                    }
                } else if (!eVar.equals(eVar2)) {
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        List list = this.f22233b;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        e eVar = this.f22234c;
        if (eVar != null) {
            iHashCode = eVar.hashCode();
        }
        return iHashCode ^ ((iHashCode2 ^ 1000003) * 1000003);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f22233b);
        String strValueOf2 = String.valueOf(this.f22234c);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 38 + strValueOf2.length() + 1);
        a2.b.q(sb2, "GmsDocumentScanningResult{pages=", strValueOf, ", pdf=", strValueOf2);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeList(this.f22233b);
        parcel.writeParcelable(this.f22234c, i11);
    }
}

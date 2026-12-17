package ba;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import na.tf;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends q9.a {
    public static final Parcelable.Creator<i> CREATOR = new android.support.v4.media.a(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f2589b;

    public i(ArrayList arrayList) {
        this.f2589b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        List list = ((i) obj).f2589b;
        List list2 = this.f2589b;
        if (list2 == null && list == null) {
            return true;
        }
        return list2 != null && list != null && list2.containsAll(list) && list.containsAll(list2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final JSONArray g() {
        try {
            JSONArray jSONArray = new JSONArray();
            List list = this.f2589b;
            if (list != null) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    j jVar = (j) list.get(i11);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put((int) jVar.f2592d);
                    jSONArray2.put((int) jVar.f2591c);
                    jSONArray2.put((int) jVar.f2592d);
                    jSONArray.put(i11, jSONArray2);
                }
            }
            return jSONArray;
        } catch (JSONException e10) {
            throw new RuntimeException("Error encoding UvmEntries to JSON object", e10);
        }
    }

    public final int hashCode() {
        List list = this.f2589b;
        return Arrays.hashCode(new Object[]{list == null ? null : new HashSet(list)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.k(parcel, 1, this.f2589b);
        tf.n(iM, parcel);
    }
}

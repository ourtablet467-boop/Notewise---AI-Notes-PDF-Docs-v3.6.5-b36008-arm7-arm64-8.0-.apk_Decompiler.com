package l9;

import android.os.Parcel;
import android.os.Parcelable;
import g.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends q9.a {
    public static final Parcelable.Creator<b> CREATOR = new i(23);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f27252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27253c;

    public b(List list, boolean z5) {
        if (z5) {
            boolean z11 = true;
            if (list != null && !list.isEmpty()) {
                z11 = false;
            }
            e0.i("deleteAll was set to true but other constraint(s) was also provided: keys", z11);
        }
        this.f27253c = z5;
        this.f27252b = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                e0.e(str, "Element in keys cannot be null or empty");
                this.f27252b.add(str);
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.i(parcel, 1, Collections.unmodifiableList(this.f27252b));
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f27253c ? 1 : 0);
        tf.n(iM, parcel);
    }
}

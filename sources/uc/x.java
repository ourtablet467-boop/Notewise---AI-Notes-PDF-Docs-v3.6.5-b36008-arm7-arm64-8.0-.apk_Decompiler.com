package uc;

import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient androidx.datastore.preferences.protobuf.d1 f41350b;

    public abstract SortedMap a();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        j4 j4Var = (j4) this;
        androidx.datastore.preferences.protobuf.d1 d1Var = j4Var.f41350b;
        if (d1Var == null) {
            d1Var = new androidx.datastore.preferences.protobuf.d1(j4Var, 6);
            j4Var.f41350b = d1Var;
        }
        j4 j4Var2 = (j4) xVar;
        androidx.datastore.preferences.protobuf.d1 d1Var2 = j4Var2.f41350b;
        if (d1Var2 == null) {
            d1Var2 = new androidx.datastore.preferences.protobuf.d1(j4Var2, 6);
            j4Var2.f41350b = d1Var2;
        }
        return d1Var.equals(d1Var2);
    }

    public final int hashCode() {
        j4 j4Var = (j4) this;
        androidx.datastore.preferences.protobuf.d1 d1Var = j4Var.f41350b;
        if (d1Var == null) {
            d1Var = new androidx.datastore.preferences.protobuf.d1(j4Var, 6);
            j4Var.f41350b = d1Var;
        }
        return d1Var.hashCode();
    }

    public final String toString() {
        return a().toString();
    }
}

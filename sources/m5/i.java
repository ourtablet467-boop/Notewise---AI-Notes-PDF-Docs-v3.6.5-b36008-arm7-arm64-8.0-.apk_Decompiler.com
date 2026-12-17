package m5;

import java.util.ArrayList;
import java.util.List;
import k50.r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f28487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f28488d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    public i(String name, boolean z5, List columns, List orders) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(orders, "orders");
        this.f28485a = name;
        this.f28486b = z5;
        this.f28487c = columns;
        this.f28488d = orders;
        List arrayList = orders;
        if (arrayList.isEmpty()) {
            int size = columns.size();
            arrayList = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add("ASC");
            }
        }
        this.f28488d = (List) arrayList;
    }

    public final boolean equals(Object obj) {
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            String str = iVar.f28485a;
            if (this.f28486b == iVar.f28486b && Intrinsics.areEqual(this.f28487c, iVar.f28487c) && Intrinsics.areEqual(this.f28488d, iVar.f28488d)) {
                String str2 = this.f28485a;
                return r.J(str2, "index_", false) ? r.J(str, "index_", false) : Intrinsics.areEqual(str2, str);
            }
        }
        return false;
    }

    public final int hashCode() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        String str = this.f28485a;
        return this.f28488d.hashCode() + ((this.f28487c.hashCode() + ((((r.J(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f28486b ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        return k50.k.b(k50.k.d("\n            |Index {\n            |   name = '" + this.f28485a + "',\n            |   unique = '" + this.f28486b + "',\n            |   columns = {" + k.d(this.f28487c) + "\n            |   orders = {" + k.c(this.f28488d) + "\n            |}\n        "));
    }
}

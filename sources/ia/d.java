package ia;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23236b;

    public d(Object obj) {
        this.f23236b = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        Object obj2 = ((d) obj).f23236b;
        Object obj3 = this.f23236b;
        return obj3 == obj2 || obj3.equals(obj2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23236b});
    }

    public final String toString() {
        return df.f.l("Suppliers.ofInstance(", this.f23236b.toString(), ")");
    }
}

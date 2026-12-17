package o40;

import com.huawei.hms.network.embedded.c4;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f31503d;

    public m(Object obj, Object obj2, Object obj3) {
        this.f31501b = obj;
        this.f31502c = obj2;
        this.f31503d = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f31501b, mVar.f31501b) && Intrinsics.areEqual(this.f31502c, mVar.f31502c) && Intrinsics.areEqual(this.f31503d, mVar.f31503d);
    }

    public final int hashCode() {
        Object obj = this.f31501b;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f31502c;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f31503d;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f31501b + ", " + this.f31502c + ", " + this.f31503d + c4.f11940l;
    }
}

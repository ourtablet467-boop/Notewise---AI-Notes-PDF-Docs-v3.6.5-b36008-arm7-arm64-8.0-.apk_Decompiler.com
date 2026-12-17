package o40;

import com.huawei.hms.network.embedded.c4;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31492c;

    public h(Object obj, Object obj2) {
        this.f31491b = obj;
        this.f31492c = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f31491b, hVar.f31491b) && Intrinsics.areEqual(this.f31492c, hVar.f31492c);
    }

    public final int hashCode() {
        Object obj = this.f31491b;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f31492c;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f31491b + ", " + this.f31492c + c4.f11940l;
    }
}

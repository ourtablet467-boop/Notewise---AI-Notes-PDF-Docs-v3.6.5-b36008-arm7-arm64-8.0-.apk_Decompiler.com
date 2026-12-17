package f2;

import com.huawei.hms.network.embedded.c4;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f18908a = new LinkedHashMap();

    public abstract Object a(b bVar);

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (Intrinsics.areEqual(this.f18908a, ((c) obj).f18908a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f18908a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f18908a + c4.f11940l;
    }
}

package cr;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import rs.tYZV.rDwfgPvJwavdOj;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15628a = new HashMap();

    public final String b() {
        return (String) this.f15628a.get(RemoteMessageConst.DATA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f15628a.containsKey(RemoteMessageConst.DATA) != bVar.f15628a.containsKey(RemoteMessageConst.DATA)) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(bVar.b())) {
                return false;
            }
            return true;
        }
        if (bVar.b() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (b() != null ? b().hashCode() : 0);
    }

    public final String toString() {
        return "AIInsightDialogFragmentArgs{data=" + b() + "}";
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static b a(Bundle bundle) {
        b bVar = new b();
        if (!df.f.t(bundle, b.class, RemoteMessageConst.DATA)) {
            throw new IllegalArgumentException("Required argument \"data\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(RemoteMessageConst.DATA);
        if (string == null) {
            throw new IllegalArgumentException(rDwfgPvJwavdOj.etHmq);
        }
        bVar.f15628a.put(RemoteMessageConst.DATA, string);
        return bVar;
    }
}

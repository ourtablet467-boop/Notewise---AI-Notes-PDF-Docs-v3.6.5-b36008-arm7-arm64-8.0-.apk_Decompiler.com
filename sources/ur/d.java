package ur;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import s3.NmQI.dkBqHxjtKjAwuU;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f41522a = new HashMap();

    public final String b() {
        return (String) this.f41522a.get(RemoteMessageConst.DATA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f41522a.containsKey(RemoteMessageConst.DATA) != dVar.f41522a.containsKey(RemoteMessageConst.DATA)) {
            return false;
        }
        if (b() != null) {
            if (!b().equals(dVar.b())) {
                return false;
            }
            return true;
        }
        if (dVar.b() != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 31 + (b() != null ? b().hashCode() : 0);
    }

    public final String toString() {
        return "NoteLinkDialogFragmentArgs{data=" + b() + "}";
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static d a(Bundle bundle) {
        d dVar = new d();
        if (!df.f.t(bundle, d.class, RemoteMessageConst.DATA)) {
            throw new IllegalArgumentException(dkBqHxjtKjAwuU.ffhUfiQ);
        }
        String string = bundle.getString(RemoteMessageConst.DATA);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"data\" is marked as non-null but was passed a null value.");
        }
        dVar.f41522a.put(RemoteMessageConst.DATA, string);
        return dVar;
    }
}

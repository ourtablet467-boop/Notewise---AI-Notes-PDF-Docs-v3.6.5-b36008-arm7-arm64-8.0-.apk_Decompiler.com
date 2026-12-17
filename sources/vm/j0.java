package vm;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43364a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public j0(String str) {
        HashMap map = new HashMap();
        this.f43364a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"data\" is marked as non-null but was passed a null value.");
        }
        map.put(RemoteMessageConst.DATA, str);
    }

    public final String a() {
        return (String) this.f43364a.get(RemoteMessageConst.DATA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass()) {
            return false;
        }
        j0 j0Var = (j0) obj;
        if (this.f43364a.containsKey(RemoteMessageConst.DATA) != j0Var.f43364a.containsKey(RemoteMessageConst.DATA)) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(j0Var.a())) {
                return false;
            }
            return true;
        }
        if (j0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_file_import_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43364a;
        if (map.containsKey(RemoteMessageConst.DATA)) {
            bundle.putString(RemoteMessageConst.DATA, (String) map.get(RemoteMessageConst.DATA));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_file_import_dialog);
    }

    public final String toString() {
        return "OpenFileImportDialog(actionId=2131363277){data=" + a() + "}";
    }
}

package hp;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22466a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public w(String str) {
        HashMap map = new HashMap();
        this.f22466a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"data\" is marked as non-null but was passed a null value.");
        }
        map.put(RemoteMessageConst.DATA, str);
    }

    public final String a() {
        return (String) this.f22466a.get(RemoteMessageConst.DATA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f22466a.containsKey(RemoteMessageConst.DATA) != wVar.f22466a.containsKey(RemoteMessageConst.DATA)) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(wVar.a())) {
                return false;
            }
            return true;
        }
        if (wVar.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.home_to_delete_forever_confirmation_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f22466a;
        if (map.containsKey(RemoteMessageConst.DATA)) {
            bundle.putString(RemoteMessageConst.DATA, (String) map.get(RemoteMessageConst.DATA));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.home_to_delete_forever_confirmation_dialog);
    }

    public final String toString() {
        return "HomeToDeleteForeverConfirmationDialog(actionId=2131362744){data=" + a() + "}";
    }
}

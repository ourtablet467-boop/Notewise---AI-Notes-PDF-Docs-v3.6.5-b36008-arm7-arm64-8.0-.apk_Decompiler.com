package xq;

import android.os.Bundle;
import com.yygg.note.app.R;
import cy.ppZw.ESQJm;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f45431a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public n0(String str) {
        HashMap map = new HashMap();
        this.f45431a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"external_uri_path\" is marked as non-null but was passed a null value.");
        }
        map.put("external_uri_path", str);
    }

    public final String a() {
        return (String) this.f45431a.get("external_uri_path");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        n0 n0Var = (n0) obj;
        HashMap map = this.f45431a;
        String str = ESQJm.VxgkPTgTdmTGn;
        if (map.containsKey(str) != n0Var.f45431a.containsKey(str)) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(n0Var.a())) {
                return false;
            }
            return true;
        }
        if (n0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_confirm_to_open_external_uri_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f45431a;
        if (map.containsKey("external_uri_path")) {
            bundle.putString("external_uri_path", (String) map.get("external_uri_path"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_confirm_to_open_external_uri_dialog);
    }

    public final String toString() {
        return "OpenConfirmToOpenExternalUriDialog(actionId=2131363265){externalUriPath=" + a() + "}";
    }
}

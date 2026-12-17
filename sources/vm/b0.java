package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43273a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b0(String str) {
        HashMap map = new HashMap();
        this.f43273a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"verify_password_request\" is marked as non-null but was passed a null value.");
        }
        map.put("verify_password_request", str);
    }

    public final String a() {
        return (String) this.f43273a.get("verify_password_request");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b0.class != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f43273a.containsKey("verify_password_request") != b0Var.f43273a.containsKey("verify_password_request")) {
            return false;
        }
        if (a() != null) {
            if (!a().equals(b0Var.a())) {
                return false;
            }
            return true;
        }
        if (b0Var.a() != null) {
            return false;
        }
        return true;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_verify_password_dialog;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43273a;
        if (map.containsKey("verify_password_request")) {
            bundle.putString("verify_password_request", (String) map.get("verify_password_request"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.open_verify_password_dialog);
    }

    public final String toString() {
        return "OpenVerifyPasswordDialog(actionId=2131363341){verifyPasswordRequest=" + a() + "}";
    }
}

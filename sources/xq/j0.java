package xq;

import android.os.Bundle;
import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f45397a;

    public final String a() {
        return (String) this.f45397a.get("selection_request");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j0.class != obj.getClass()) {
            return false;
        }
        j0 j0Var = (j0) obj;
        if (this.f45397a.containsKey("selection_request") != j0Var.f45397a.containsKey("selection_request")) {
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
        return R.id.note_fragment_to_selection_screenshot_fragment;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f45397a;
        if (map.containsKey("selection_request")) {
            bundle.putString("selection_request", (String) map.get("selection_request"));
        }
        return bundle;
    }

    public final int hashCode() {
        return s.f.j(31, a() != null ? a().hashCode() : 0, 31, R.id.note_fragment_to_selection_screenshot_fragment);
    }

    public final String toString() {
        return "NoteFragmentToSelectionScreenshotFragment(actionId=2131363151){selectionRequest=" + a() + "}";
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public j0(String str) {
        HashMap map = new HashMap();
        this.f45397a = map;
        if (str != null) {
            map.put("selection_request", str);
            return;
        }
        throw new IllegalArgumentException(CqsJUZKtUNme.EzHL);
    }
}

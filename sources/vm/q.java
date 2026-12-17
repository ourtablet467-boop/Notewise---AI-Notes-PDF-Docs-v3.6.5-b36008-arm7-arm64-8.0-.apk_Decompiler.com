package vm;

import android.os.Bundle;
import com.yygg.note.app.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements u4.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43416a;

    public q(boolean z5) {
        HashMap map = new HashMap();
        this.f43416a = map;
        map.put("isLocalDataTooLarge", Boolean.valueOf(z5));
    }

    public final boolean a() {
        return ((Boolean) this.f43416a.get("isLocalDataTooLarge")).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f43416a.containsKey("isLocalDataTooLarge") == qVar.f43416a.containsKey("isLocalDataTooLarge") && a() == qVar.a()) {
            return true;
        }
        return false;
    }

    @Override // u4.b0
    public final int getActionId() {
        return R.id.open_cloud_preparation_fragment;
    }

    @Override // u4.b0
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        HashMap map = this.f43416a;
        if (map.containsKey("isLocalDataTooLarge")) {
            bundle.putBoolean("isLocalDataTooLarge", ((Boolean) map.get("isLocalDataTooLarge")).booleanValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return (((a() ? 1 : 0) + 31) * 31) + R.id.open_cloud_preparation_fragment;
    }

    public final String toString() {
        return "OpenCloudPreparationFragment(actionId=2131363262){isLocalDataTooLarge=" + a() + "}";
    }
}

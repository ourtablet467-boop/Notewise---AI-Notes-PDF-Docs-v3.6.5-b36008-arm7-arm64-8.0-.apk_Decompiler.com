package tl;

import io.ably.lib.platform.Oq.tgIawRYiTG;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends fj.g {
    private final fj.c groupComparisonType;
    private final String modifyComparisonKey;

    public f() {
        super(com.onesignal.user.internal.operations.impl.executors.i.LOGIN_USER);
        this.modifyComparisonKey = "";
        this.groupComparisonType = fj.c.CREATE;
    }

    private final void setAppId(String str) {
        com.onesignal.common.modeling.i.setStringProperty$default(this, "appId", str, null, false, 12, null);
    }

    private final void setOnesignalId(String str) {
        com.onesignal.common.modeling.i.setStringProperty$default(this, "onesignalId", str, null, false, 12, null);
    }

    public final String getAppId() {
        return com.onesignal.common.modeling.i.getStringProperty$default(this, "appId", null, 2, null);
    }

    @Override // fj.g
    public String getApplyToRecordId() {
        String existingOnesignalId = getExistingOnesignalId();
        if (existingOnesignalId == null) {
            existingOnesignalId = getOnesignalId();
        }
        return existingOnesignalId;
    }

    @Override // fj.g
    public boolean getCanStartExecute() {
        if (getExistingOnesignalId() != null) {
            com.onesignal.common.d dVar = com.onesignal.common.d.INSTANCE;
            String existingOnesignalId = getExistingOnesignalId();
            Intrinsics.checkNotNull(existingOnesignalId);
            if (dVar.isLocalId(existingOnesignalId)) {
                return false;
            }
        }
        return true;
    }

    @Override // fj.g
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getExistingOnesignalId() {
        return com.onesignal.common.modeling.i.getOptStringProperty$default(this, "existingOnesignalId", null, 2, null);
    }

    @Override // fj.g
    public fj.c getGroupComparisonType() {
        return this.groupComparisonType;
    }

    @Override // fj.g
    public String getModifyComparisonKey() {
        return this.modifyComparisonKey;
    }

    public final String getOnesignalId() {
        return com.onesignal.common.modeling.i.getStringProperty$default(this, "onesignalId", null, 2, null);
    }

    public final void setExistingOnesignalId$com_onesignal_core(String str) {
        com.onesignal.common.modeling.i.setOptStringProperty$default(this, "existingOnesignalId", str, null, false, 12, null);
    }

    @Override // fj.g
    public void translateIds(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.containsKey(getExistingOnesignalId())) {
            String str = map.get(getExistingOnesignalId());
            Intrinsics.checkNotNull(str);
            setExistingOnesignalId$com_onesignal_core(str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(String str, String onesignalId, String str2, String str3) {
        this();
        Intrinsics.checkNotNullParameter(str, tgIawRYiTG.XxNkvqV);
        Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
        setAppId(str);
        setOnesignalId(onesignalId);
        setExternalId$com_onesignal_core(str2);
        setExistingOnesignalId$com_onesignal_core(str3);
    }

    public /* synthetic */ f(String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i11 & 8) != 0 ? null : str4);
    }
}

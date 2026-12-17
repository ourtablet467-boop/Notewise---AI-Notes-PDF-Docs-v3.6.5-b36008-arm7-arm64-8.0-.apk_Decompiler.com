package com.yygg.note.app.firebase.data;

import java.util.Objects;
import k2.a;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class RemoteConfigLowLatencyConfig extends a {
    private final String[] deviceModelsToDisableLowLatency;
    private final String[] deviceModelsToEnableLowLatency;

    public RemoteConfigLowLatencyConfig(String[] strArr, String[] strArr2) {
        this.deviceModelsToEnableLowLatency = strArr;
        this.deviceModelsToDisableLowLatency = strArr2;
    }

    public String[] deviceModelsToDisableLowLatency() {
        return this.deviceModelsToDisableLowLatency;
    }

    public String[] deviceModelsToEnableLowLatency() {
        return this.deviceModelsToEnableLowLatency;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof RemoteConfigLowLatencyConfig) {
            RemoteConfigLowLatencyConfig remoteConfigLowLatencyConfig = (RemoteConfigLowLatencyConfig) obj;
            if (Objects.equals(this.deviceModelsToEnableLowLatency, remoteConfigLowLatencyConfig.deviceModelsToEnableLowLatency) && Objects.equals(this.deviceModelsToDisableLowLatency, remoteConfigLowLatencyConfig.deviceModelsToDisableLowLatency)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String[] strArr = this.deviceModelsToEnableLowLatency;
        String[] strArr2 = this.deviceModelsToDisableLowLatency;
        return Objects.hashCode(strArr2) + (Objects.hashCode(strArr) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.deviceModelsToEnableLowLatency, this.deviceModelsToDisableLowLatency};
        String[] strArrSplit = "deviceModelsToEnableLowLatency;deviceModelsToDisableLowLatency".length() == 0 ? new String[0] : "deviceModelsToEnableLowLatency;deviceModelsToDisableLowLatency".split(";");
        StringBuilder sb2 = new StringBuilder("RemoteConfigLowLatencyConfig[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}

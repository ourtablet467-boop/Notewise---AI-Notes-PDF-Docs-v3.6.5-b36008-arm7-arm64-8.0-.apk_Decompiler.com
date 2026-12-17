package com.yygg.note.app.firebase.data;

import java.util.Objects;
import k2.a;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class RemoteConfigOcrConfig extends a {
    private final Integer ocrPagePreviewUploadDebounceSeconds;

    public RemoteConfigOcrConfig(Integer num) {
        this.ocrPagePreviewUploadDebounceSeconds = num;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof RemoteConfigOcrConfig) && Objects.equals(this.ocrPagePreviewUploadDebounceSeconds, ((RemoteConfigOcrConfig) obj).ocrPagePreviewUploadDebounceSeconds);
    }

    public final int hashCode() {
        return Objects.hashCode(this.ocrPagePreviewUploadDebounceSeconds);
    }

    public Integer ocrPagePreviewUploadDebounceSeconds() {
        return this.ocrPagePreviewUploadDebounceSeconds;
    }

    public final String toString() {
        Object[] objArr = {this.ocrPagePreviewUploadDebounceSeconds};
        String[] strArrSplit = "ocrPagePreviewUploadDebounceSeconds".length() == 0 ? new String[0] : "ocrPagePreviewUploadDebounceSeconds".split(";");
        StringBuilder sb2 = new StringBuilder("RemoteConfigOcrConfig[");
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

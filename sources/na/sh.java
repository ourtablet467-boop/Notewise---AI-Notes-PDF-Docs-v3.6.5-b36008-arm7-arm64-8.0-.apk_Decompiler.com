package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class sh {
    public final boolean equals(Object obj) {
        if (obj != this && !(obj instanceof sh)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return -991236229;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(String.valueOf(true).length() + 103 + String.valueOf(1).length() + 1);
        sb2.append("MLKitLoggingOptions{libraryName=play-services-mlkit-document-scanner, enableFirelog=true, firelogEventType=1}");
        return sb2.toString();
    }
}

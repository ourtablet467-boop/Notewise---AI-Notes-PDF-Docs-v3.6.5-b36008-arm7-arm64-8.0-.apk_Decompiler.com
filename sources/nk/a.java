package nk;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private boolean isDeniedByLifecycleCallback;
    private boolean isOneSignalPayload;
    private boolean isWorkManagerProcessing;

    public final boolean isProcessed() {
        return !this.isOneSignalPayload || this.isDeniedByLifecycleCallback || this.isWorkManagerProcessing;
    }

    public final boolean isWorkManagerProcessing() {
        return this.isWorkManagerProcessing;
    }

    public final void setDeniedByLifecycleCallback(boolean z5) {
        this.isDeniedByLifecycleCallback = z5;
    }

    public final void setOneSignalPayload(boolean z5) {
        this.isOneSignalPayload = z5;
    }

    public final void setWorkManagerProcessing(boolean z5) {
        this.isWorkManagerProcessing = z5;
    }
}

package cj;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private final String payload;
    private final Integer retryAfterSeconds;
    private final Integer retryLimit;
    private final int statusCode;
    private final Throwable throwable;

    public a(int i11, String str, Throwable th2, Integer num, Integer num2) {
        this.statusCode = i11;
        this.payload = str;
        this.throwable = th2;
        this.retryAfterSeconds = num;
        this.retryLimit = num2;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final Integer getRetryAfterSeconds() {
        return this.retryAfterSeconds;
    }

    public final Integer getRetryLimit() {
        return this.retryLimit;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final boolean isClientError() {
        int i11 = this.statusCode;
        return 400 <= i11 && i11 < 500;
    }

    public final boolean isSuccess() {
        int i11 = this.statusCode;
        return i11 == 200 || i11 == 202 || i11 == 304 || i11 == 201;
    }

    public /* synthetic */ a(int i11, String str, Throwable th2, Integer num, Integer num2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, (i12 & 4) != 0 ? null : th2, (i12 & 8) != 0 ? null : num, (i12 & 16) != 0 ? null : num2);
    }
}

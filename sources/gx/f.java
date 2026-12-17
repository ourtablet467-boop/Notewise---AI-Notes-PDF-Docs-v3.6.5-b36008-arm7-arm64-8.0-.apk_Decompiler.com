package gx;

import com.revenuecat.purchases.PurchasesErrorCode;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f20868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f20869b;

    static {
        int[] iArr = new int[PurchasesErrorCode.values().length];
        f20869b = iArr;
        try {
            iArr[PurchasesErrorCode.PaymentPendingError.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f20869b[PurchasesErrorCode.ReceiptAlreadyInUseError.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[z.d.f(7).length];
        f20868a = iArr2;
        try {
            iArr2[0] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f20868a[2] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f20868a[3] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f20868a[1] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f20868a[4] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f20868a[5] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f20868a[6] = 7;
        } catch (NoSuchFieldError unused9) {
        }
    }
}

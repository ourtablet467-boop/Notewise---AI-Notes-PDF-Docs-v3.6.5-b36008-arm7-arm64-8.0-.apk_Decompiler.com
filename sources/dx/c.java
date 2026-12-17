package dx;

import com.google.protobuf.e2;
import com.google.protobuf.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.protobuf.l0 implements x1 {
    public static final int BILLING_PERIOD_FIELD_NUMBER = 2;
    public static final int CURRENCY_CODE_FIELD_NUMBER = 8;
    private static final c DEFAULT_INSTANCE;
    public static final int IS_FREE_TRIAL_AVAILABLE_FIELD_NUMBER = 7;
    public static final int PACKAGE_IDENTIFIER_FIELD_NUMBER = 3;
    private static volatile e2 PARSER = null;
    public static final int PRICE_AMOUNT_MICROS_FIELD_NUMBER = 6;
    public static final int PRODUCT_ID_FIELD_NUMBER = 4;
    public static final int READABLE_PRICE_FIELD_NUMBER = 5;
    public static final int STORAGE_TIER_FIELD_NUMBER = 1;
    private int billingPeriod_;
    private boolean isFreeTrialAvailable_;
    private long priceAmountMicros_;
    private int storageTier_;
    private String packageIdentifier_ = "";
    private String productId_ = "";
    private String readablePrice_ = "";
    private String currencyCode_ = "";

    static {
        c cVar = new c();
        DEFAULT_INSTANCE = cVar;
        com.google.protobuf.l0.registerDefaultInstance(c.class, cVar);
    }

    public static b D() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(c cVar, t tVar) {
        cVar.getClass();
        cVar.billingPeriod_ = tVar.getNumber();
    }

    public static void m(c cVar, String str) {
        cVar.getClass();
        str.getClass();
        cVar.currencyCode_ = str;
    }

    public static void n(c cVar, boolean z5) {
        cVar.isFreeTrialAvailable_ = z5;
    }

    public static void o(c cVar, String str) {
        cVar.getClass();
        str.getClass();
        cVar.packageIdentifier_ = str;
    }

    public static void p(c cVar, long j11) {
        cVar.priceAmountMicros_ = j11;
    }

    public static void q(c cVar, String str) {
        cVar.getClass();
        str.getClass();
        cVar.productId_ = str;
    }

    public static void r(c cVar, String str) {
        cVar.getClass();
        str.getClass();
        cVar.readablePrice_ = str;
    }

    public static void s(c cVar, m mVar) {
        cVar.getClass();
        cVar.storageTier_ = mVar.getNumber();
    }

    public static c v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.readablePrice_;
    }

    public final m B() {
        m mVarA = m.a(this.storageTier_);
        if (mVarA == null) {
            mVarA = m.UNRECOGNIZED;
        }
        return mVarA;
    }

    public final int C() {
        return this.storageTier_;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\f\u0002\f\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u0002\u0007\u0007\bȈ", new Object[]{"storageTier_", "billingPeriod_", "packageIdentifier_", "productId_", "readablePrice_", "priceAmountMicros_", "isFreeTrialAvailable_", "currencyCode_"});
            case 3:
                return new c();
            case 4:
                return new b(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (c.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new com.google.protobuf.h0(DEFAULT_INSTANCE);
                            PARSER = h0Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return h0Var;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final t t() {
        t tVar;
        int i11 = this.billingPeriod_;
        if (i11 == 0) {
            tVar = t.SUBSCRIPTION_BILLING_PERIOD_UNKNOWN;
        } else if (i11 != 1) {
            tVar = i11 != 2 ? null : t.SUBSCRIPTION_BILLING_PERIOD_YEARLY;
        } else {
            tVar = t.SUBSCRIPTION_BILLING_PERIOD_MONTHLY;
        }
        if (tVar == null) {
            tVar = t.UNRECOGNIZED;
        }
        return tVar;
    }

    public final String u() {
        return this.currencyCode_;
    }

    public final boolean w() {
        return this.isFreeTrialAvailable_;
    }

    public final String x() {
        return this.packageIdentifier_;
    }

    public final long y() {
        return this.priceAmountMicros_;
    }

    public final String z() {
        return this.productId_;
    }
}

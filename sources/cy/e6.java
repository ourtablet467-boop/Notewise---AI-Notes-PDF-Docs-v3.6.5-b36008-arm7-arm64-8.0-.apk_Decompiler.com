package cy;

import com.huawei.agconnect.config.naP.hQxdeJovh;
import w70.kPhI.mpuninjbYrVp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e6 extends com.google.protobuf.l0 implements com.google.protobuf.x1 {
    public static final int BOTTOMEDGELEFTMARGIN_FIELD_NUMBER = 8;
    public static final int BOTTOMEDGELENGTH_FIELD_NUMBER = 7;
    public static final int BOTTOMEDGERIGHTMARGIN_FIELD_NUMBER = 9;
    private static final e6 DEFAULT_INSTANCE;
    public static final int ISPXPERMILLIMETERSTABLE_FIELD_NUMBER = 5;
    public static final int LEFTEDGEANGLE_FIELD_NUMBER = 13;
    public static final int LEFTEDGELEFTMARGIN_FIELD_NUMBER = 11;
    public static final int LEFTEDGELENGTH_FIELD_NUMBER = 10;
    public static final int LEFTEDGERIGHTMARGIN_FIELD_NUMBER = 12;
    public static final int MINUNITPERMAXUNIT_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.e2 PARSER = null;
    public static final int PXPERMILLIMETER_FIELD_NUMBER = 4;
    public static final int PXPERMINUNITGRADUATION_FIELD_NUMBER = 3;
    public static final int RIGHTEDGEANGLE_FIELD_NUMBER = 17;
    public static final int RIGHTEDGELEFTMARGIN_FIELD_NUMBER = 15;
    public static final int RIGHTEDGELENGTH_FIELD_NUMBER = 14;
    public static final int RIGHTEDGERIGHTMARGIN_FIELD_NUMBER = 16;
    public static final int SHOULDDRAWHIGHPRECISIONWHENSTABLE_FIELD_NUMBER = 6;
    public static final int TRIANGLE_TYPE_FIELD_NUMBER = 1;
    private float bottomEdgeLeftMargin_;
    private float bottomEdgeLength_;
    private float bottomEdgeRightMargin_;
    private boolean isPxPerMillimeterStable_;
    private int leftEdgeAngle_;
    private float leftEdgeLeftMargin_;
    private float leftEdgeLength_;
    private float leftEdgeRightMargin_;
    private int minUnitPerMaxUnit_;
    private float pxPerMillimeter_;
    private float pxPerMinUnitGraduation_;
    private int rightEdgeAngle_;
    private float rightEdgeLeftMargin_;
    private float rightEdgeLength_;
    private float rightEdgeRightMargin_;
    private boolean shouldDrawHighPrecisionWhenStable_;
    private int triangleType_;

    static {
        e6 e6Var = new e6();
        DEFAULT_INSTANCE = e6Var;
        com.google.protobuf.l0.registerDefaultInstance(e6.class, e6Var);
    }

    public static void A(e6 e6Var, boolean z5) {
        e6Var.shouldDrawHighPrecisionWhenStable_ = z5;
    }

    public static void B(e6 e6Var, a8 a8Var) {
        e6Var.getClass();
        e6Var.triangleType_ = a8Var.getNumber();
    }

    public static e6 F() {
        return DEFAULT_INSTANCE;
    }

    public static d6 U() {
        return (d6) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(e6 e6Var, float f10) {
        e6Var.bottomEdgeLeftMargin_ = f10;
    }

    public static void m(e6 e6Var, float f10) {
        e6Var.bottomEdgeLength_ = f10;
    }

    public static void n(e6 e6Var, float f10) {
        e6Var.bottomEdgeRightMargin_ = f10;
    }

    public static void o(e6 e6Var, boolean z5) {
        e6Var.isPxPerMillimeterStable_ = z5;
    }

    public static void p(e6 e6Var, int i11) {
        e6Var.leftEdgeAngle_ = i11;
    }

    public static void q(e6 e6Var, float f10) {
        e6Var.leftEdgeLeftMargin_ = f10;
    }

    public static void r(e6 e6Var, float f10) {
        e6Var.leftEdgeLength_ = f10;
    }

    public static void s(e6 e6Var, float f10) {
        e6Var.leftEdgeRightMargin_ = f10;
    }

    public static void t(e6 e6Var, int i11) {
        e6Var.minUnitPerMaxUnit_ = i11;
    }

    public static void u(e6 e6Var, float f10) {
        e6Var.pxPerMillimeter_ = f10;
    }

    public static void v(e6 e6Var, float f10) {
        e6Var.pxPerMinUnitGraduation_ = f10;
    }

    public static void w(e6 e6Var, int i11) {
        e6Var.rightEdgeAngle_ = i11;
    }

    public static void x(e6 e6Var, float f10) {
        e6Var.rightEdgeLeftMargin_ = f10;
    }

    public static void y(e6 e6Var, float f10) {
        e6Var.rightEdgeLength_ = f10;
    }

    public static void z(e6 e6Var, float f10) {
        e6Var.rightEdgeRightMargin_ = f10;
    }

    public final float C() {
        return this.bottomEdgeLeftMargin_;
    }

    public final float D() {
        return this.bottomEdgeLength_;
    }

    public final float E() {
        return this.bottomEdgeRightMargin_;
    }

    public final boolean G() {
        return this.isPxPerMillimeterStable_;
    }

    public final int H() {
        return this.leftEdgeAngle_;
    }

    public final float I() {
        return this.leftEdgeLeftMargin_;
    }

    public final float J() {
        return this.leftEdgeLength_;
    }

    public final float K() {
        return this.leftEdgeRightMargin_;
    }

    public final int L() {
        return this.minUnitPerMaxUnit_;
    }

    public final float M() {
        return this.pxPerMillimeter_;
    }

    public final float N() {
        return this.pxPerMinUnitGraduation_;
    }

    public final int O() {
        return this.rightEdgeAngle_;
    }

    public final float P() {
        return this.rightEdgeLeftMargin_;
    }

    public final float Q() {
        return this.rightEdgeLength_;
    }

    public final float R() {
        return this.rightEdgeRightMargin_;
    }

    public final boolean S() {
        return this.shouldDrawHighPrecisionWhenStable_;
    }

    public final a8 T() {
        a8 a8VarA = a8.a(this.triangleType_);
        if (a8VarA == null) {
            a8VarA = a8.UNRECOGNIZED;
        }
        return a8VarA;
    }

    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        com.google.protobuf.e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0011\u0000\u0000\u0001\u0011\u0011\u0000\u0000\u0000\u0001\f\u0002\u0004\u0003\u0001\u0004\u0001\u0005\u0007\u0006\u0007\u0007\u0001\b\u0001\t\u0001\n\u0001\u000b\u0001\f\u0001\r\u0004\u000e\u0001\u000f\u0001\u0010\u0001\u0011\u0004", new Object[]{"triangleType_", "minUnitPerMaxUnit_", "pxPerMinUnitGraduation_", "pxPerMillimeter_", "isPxPerMillimeterStable_", "shouldDrawHighPrecisionWhenStable_", "bottomEdgeLength_", "bottomEdgeLeftMargin_", hQxdeJovh.HMebUZQbsOBtzdc, "leftEdgeLength_", "leftEdgeLeftMargin_", mpuninjbYrVp.UNpQhUuQ, "leftEdgeAngle_", "rightEdgeLength_", "rightEdgeLeftMargin_", "rightEdgeRightMargin_", "rightEdgeAngle_"});
            case 3:
                return new e6();
            case 4:
                return new d6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                com.google.protobuf.e2 e2Var = PARSER;
                if (e2Var == null) {
                    synchronized (e6.class) {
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
                }
                return e2Var;
            default:
                throw new UnsupportedOperationException();
        }
    }
}

package jq;

import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;
import cy.j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends l0 implements x1 {
    public static final int COLOR_FIELD_NUMBER = 6;
    public static final int CREATION_TIMESTAMP_FIELD_NUMBER = 9;
    private static final j DEFAULT_INSTANCE;
    public static final int DOWNLOAD_COUNT_FIELD_NUMBER = 8;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int IS_DOWNLOADED_FIELD_NUMBER = 12;
    public static final int IS_FREE_FOR_CLOUD_FIELD_NUMBER = 5;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 10;
    public static final int LIKE_COUNT_FIELD_NUMBER = 7;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int PREVIEW_URL_FIELD_NUMBER = 4;
    public static final int READABLE_PRICE_FIELD_NUMBER = 13;
    public static final int SHORT_DESCRIPTION_FIELD_NUMBER = 3;
    public static final int SHOW_DOWNLOAD_COUNT_FIELD_NUMBER = 11;
    private int bitField0_;
    private int color_;
    private long creationTimestamp_;
    private int downloadCount_;
    private boolean isDownloaded_;
    private boolean isFreeForCloud_;
    private long lastUpdatedTimestamp_;
    private int likeCount_;
    private boolean showDownloadCount_;
    private String id_ = "";
    private String name_ = "";
    private String shortDescription_ = "";
    private String previewUrl_ = "";
    private String readablePrice_ = "";

    static {
        j jVar = new j();
        DEFAULT_INSTANCE = jVar;
        l0.registerDefaultInstance(j.class, jVar);
    }

    public static i C() {
        return (i) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(j jVar, j3 j3Var) {
        jVar.getClass();
        jVar.color_ = j3Var.getNumber();
    }

    public static void m(j jVar, long j11) {
        jVar.creationTimestamp_ = j11;
    }

    public static void n(j jVar, int i11) {
        jVar.downloadCount_ = i11;
    }

    public static void o(j jVar, String str) {
        jVar.getClass();
        str.getClass();
        jVar.id_ = str;
    }

    public static void p(j jVar, boolean z5) {
        jVar.isDownloaded_ = z5;
    }

    public static void q(j jVar, boolean z5) {
        jVar.isFreeForCloud_ = z5;
    }

    public static void r(j jVar, long j11) {
        jVar.lastUpdatedTimestamp_ = j11;
    }

    public static void s(j jVar, int i11) {
        jVar.likeCount_ = i11;
    }

    public static void t(j jVar, String str) {
        jVar.getClass();
        str.getClass();
        jVar.name_ = str;
    }

    public static void u(j jVar, String str) {
        jVar.getClass();
        str.getClass();
        jVar.previewUrl_ = str;
    }

    public static void v(j jVar, String str) {
        jVar.getClass();
        str.getClass();
        jVar.bitField0_ |= 1;
        jVar.readablePrice_ = str;
    }

    public static void w(j jVar, String str) {
        jVar.getClass();
        str.getClass();
        jVar.shortDescription_ = str;
    }

    public static void x(j jVar, boolean z5) {
        jVar.showDownloadCount_ = z5;
    }

    public final boolean A() {
        return this.showDownloadCount_;
    }

    public final boolean B() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0007\u0006\f\u0007\u0004\b\u0004\t\u0002\n\u0002\u000b\u0007\f\u0007\rለ\u0000", new Object[]{"bitField0_", "id_", "name_", "shortDescription_", "previewUrl_", "isFreeForCloud_", "color_", "likeCount_", "downloadCount_", "creationTimestamp_", "lastUpdatedTimestamp_", "showDownloadCount_", "isDownloaded_", "readablePrice_"});
            case 3:
                return new j();
            case 4:
                return new i(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (j.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new h0(DEFAULT_INSTANCE);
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

    public final j3 getColor() {
        j3 j3VarA = j3.a(this.color_);
        if (j3VarA == null) {
            j3VarA = j3.UNRECOGNIZED;
        }
        return j3VarA;
    }

    public final int getDownloadCount() {
        return this.downloadCount_;
    }

    public final String getId() {
        return this.id_;
    }

    public final boolean getIsFreeForCloud() {
        return this.isFreeForCloud_;
    }

    public final String getName() {
        return this.name_;
    }

    public final String getPreviewUrl() {
        return this.previewUrl_;
    }

    public final String getShortDescription() {
        return this.shortDescription_;
    }

    public final boolean y() {
        return this.isDownloaded_;
    }

    public final String z() {
        return this.readablePrice_;
    }
}

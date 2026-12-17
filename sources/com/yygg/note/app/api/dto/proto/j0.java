package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import cy.d3;
import cy.j3;
import fk.XuY.lBAtoRHGDs;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends com.google.protobuf.l0 implements k0 {
    public static final int COLOR_FIELD_NUMBER = 7;
    public static final int CREATION_TIMESTAMP_FIELD_NUMBER = 10;
    private static final j0 DEFAULT_INSTANCE;
    public static final int DOWNLOAD_COUNT_FIELD_NUMBER = 9;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int IS_FREE_FOR_CLOUD_FIELD_NUMBER = 5;
    public static final int LAST_UPDATED_TIMESTAMP_FIELD_NUMBER = 11;
    public static final int LIKE_COUNT_FIELD_NUMBER = 8;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int PREVIEW_URL_FIELD_NUMBER = 4;
    public static final int PRICE_TIER_FIELD_NUMBER = 6;
    public static final int SHORT_DESCRIPTION_FIELD_NUMBER = 3;
    private int color_;
    private long creationTimestamp_;
    private int downloadCount_;
    private String id_;
    private boolean isFreeForCloud_;
    private long lastUpdatedTimestamp_;
    private int likeCount_;
    private String name_;
    private String previewUrl_;
    private int priceTier_;
    private String shortDescription_;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements k0 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearColor() {
            copyOnWrite();
            ((j0) this.instance).clearColor();
            return this;
        }

        public a clearCreationTimestamp() {
            copyOnWrite();
            ((j0) this.instance).clearCreationTimestamp();
            return this;
        }

        public a clearDownloadCount() {
            copyOnWrite();
            ((j0) this.instance).clearDownloadCount();
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((j0) this.instance).clearId();
            return this;
        }

        public a clearIsFreeForCloud() {
            copyOnWrite();
            ((j0) this.instance).clearIsFreeForCloud();
            return this;
        }

        public a clearLastUpdatedTimestamp() {
            copyOnWrite();
            ((j0) this.instance).clearLastUpdatedTimestamp();
            return this;
        }

        public a clearLikeCount() {
            copyOnWrite();
            ((j0) this.instance).clearLikeCount();
            return this;
        }

        public a clearName() {
            copyOnWrite();
            ((j0) this.instance).clearName();
            return this;
        }

        public a clearPreviewUrl() {
            copyOnWrite();
            ((j0) this.instance).clearPreviewUrl();
            return this;
        }

        public a clearPriceTier() {
            copyOnWrite();
            ((j0) this.instance).clearPriceTier();
            return this;
        }

        public a clearShortDescription() {
            copyOnWrite();
            ((j0) this.instance).clearShortDescription();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public j3 getColor() {
            return ((j0) this.instance).getColor();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public int getColorValue() {
            return ((j0) this.instance).getColorValue();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public long getCreationTimestamp() {
            return ((j0) this.instance).getCreationTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public int getDownloadCount() {
            return ((j0) this.instance).getDownloadCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public String getId() {
            return ((j0) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public com.google.protobuf.m getIdBytes() {
            return ((j0) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public boolean getIsFreeForCloud() {
            return ((j0) this.instance).getIsFreeForCloud();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public long getLastUpdatedTimestamp() {
            return ((j0) this.instance).getLastUpdatedTimestamp();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public int getLikeCount() {
            return ((j0) this.instance).getLikeCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public String getName() {
            return ((j0) this.instance).getName();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public com.google.protobuf.m getNameBytes() {
            return ((j0) this.instance).getNameBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public String getPreviewUrl() {
            return ((j0) this.instance).getPreviewUrl();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public com.google.protobuf.m getPreviewUrlBytes() {
            return ((j0) this.instance).getPreviewUrlBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public d3 getPriceTier() {
            return ((j0) this.instance).getPriceTier();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public int getPriceTierValue() {
            return ((j0) this.instance).getPriceTierValue();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public String getShortDescription() {
            return ((j0) this.instance).getShortDescription();
        }

        @Override // com.yygg.note.app.api.dto.proto.k0
        public com.google.protobuf.m getShortDescriptionBytes() {
            return ((j0) this.instance).getShortDescriptionBytes();
        }

        public a setColor(j3 j3Var) {
            copyOnWrite();
            ((j0) this.instance).setColor(j3Var);
            return this;
        }

        public a setColorValue(int i11) {
            copyOnWrite();
            ((j0) this.instance).setColorValue(i11);
            return this;
        }

        public a setCreationTimestamp(long j11) {
            copyOnWrite();
            ((j0) this.instance).setCreationTimestamp(j11);
            return this;
        }

        public a setDownloadCount(int i11) {
            copyOnWrite();
            ((j0) this.instance).setDownloadCount(i11);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((j0) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((j0) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setIsFreeForCloud(boolean z5) {
            copyOnWrite();
            ((j0) this.instance).setIsFreeForCloud(z5);
            return this;
        }

        public a setLastUpdatedTimestamp(long j11) {
            copyOnWrite();
            ((j0) this.instance).setLastUpdatedTimestamp(j11);
            return this;
        }

        public a setLikeCount(int i11) {
            copyOnWrite();
            ((j0) this.instance).setLikeCount(i11);
            return this;
        }

        public a setName(String str) {
            copyOnWrite();
            ((j0) this.instance).setName(str);
            return this;
        }

        public a setNameBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((j0) this.instance).setNameBytes(mVar);
            return this;
        }

        public a setPreviewUrl(String str) {
            copyOnWrite();
            ((j0) this.instance).setPreviewUrl(str);
            return this;
        }

        public a setPreviewUrlBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((j0) this.instance).setPreviewUrlBytes(mVar);
            return this;
        }

        public a setPriceTier(d3 d3Var) {
            copyOnWrite();
            ((j0) this.instance).setPriceTier(d3Var);
            return this;
        }

        public a setPriceTierValue(int i11) {
            copyOnWrite();
            ((j0) this.instance).setPriceTierValue(i11);
            return this;
        }

        public a setShortDescription(String str) {
            copyOnWrite();
            ((j0) this.instance).setShortDescription(str);
            return this;
        }

        public a setShortDescriptionBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((j0) this.instance).setShortDescriptionBytes(mVar);
            return this;
        }

        private a() {
            super(j0.DEFAULT_INSTANCE);
        }
    }

    static {
        j0 j0Var = new j0();
        DEFAULT_INSTANCE = j0Var;
        com.google.protobuf.l0.registerDefaultInstance(j0.class, j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearColor() {
        this.color_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCreationTimestamp() {
        this.creationTimestamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDownloadCount() {
        this.downloadCount_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIsFreeForCloud() {
        this.isFreeForCloud_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastUpdatedTimestamp() {
        this.lastUpdatedTimestamp_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLikeCount() {
        this.likeCount_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPreviewUrl() {
        this.previewUrl_ = getDefaultInstance().getPreviewUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPriceTier() {
        this.priceTier_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearShortDescription() {
        this.shortDescription_ = getDefaultInstance().getShortDescription();
    }

    public static j0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static j0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (j0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static j0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColor(j3 j3Var) {
        this.color_ = j3Var.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorValue(int i11) {
        this.color_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCreationTimestamp(long j11) {
        this.creationTimestamp_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDownloadCount(int i11) {
        this.downloadCount_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.id_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsFreeForCloud(boolean z5) {
        this.isFreeForCloud_ = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastUpdatedTimestamp(long j11) {
        this.lastUpdatedTimestamp_ = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLikeCount(int i11) {
        this.likeCount_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.name_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPreviewUrl(String str) {
        str.getClass();
        this.previewUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPreviewUrlBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.previewUrl_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPriceTier(d3 d3Var) {
        this.priceTier_ = d3Var.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPriceTierValue(int i11) {
        this.priceTier_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShortDescription(String str) {
        str.getClass();
        this.shortDescription_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShortDescriptionBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.shortDescription_ = mVar.x();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(com.google.protobuf.k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u0007\u0006\f\u0007\f\b\u0004\t\u0004\n\u0002\u000b\u0002", new Object[]{"id_", "name_", "shortDescription_", "previewUrl_", "isFreeForCloud_", "priceTier_", "color_", "likeCount_", "downloadCount_", "creationTimestamp_", "lastUpdatedTimestamp_"});
            case 3:
                return new j0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (j0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.k0
    public j3 getColor() {
        j3 j3VarA = j3.a(this.color_);
        if (j3VarA == null) {
            j3VarA = j3.UNRECOGNIZED;
        }
        return j3VarA;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public int getColorValue() {
        return this.color_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public long getCreationTimestamp() {
        return this.creationTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public int getDownloadCount() {
        return this.downloadCount_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public boolean getIsFreeForCloud() {
        return this.isFreeForCloud_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public long getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public int getLikeCount() {
        return this.likeCount_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public String getName() {
        return this.name_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public com.google.protobuf.m getNameBytes() {
        return com.google.protobuf.m.g(this.name_);
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public String getPreviewUrl() {
        return this.previewUrl_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public com.google.protobuf.m getPreviewUrlBytes() {
        return com.google.protobuf.m.g(this.previewUrl_);
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public d3 getPriceTier() {
        d3 d3VarA = d3.a(this.priceTier_);
        if (d3VarA == null) {
            d3VarA = d3.UNRECOGNIZED;
        }
        return d3VarA;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public int getPriceTierValue() {
        return this.priceTier_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public String getShortDescription() {
        return this.shortDescription_;
    }

    @Override // com.yygg.note.app.api.dto.proto.k0
    public com.google.protobuf.m getShortDescriptionBytes() {
        return com.google.protobuf.m.g(this.shortDescription_);
    }

    public static a newBuilder(j0 j0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(j0Var);
    }

    public static j0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (j0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static j0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    private j0() {
        String str = lBAtoRHGDs.MBmtuCicL;
        this.id_ = str;
        this.name_ = str;
        this.shortDescription_ = str;
        this.previewUrl_ = str;
    }

    public static j0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static j0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static j0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static j0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static j0 parseFrom(InputStream inputStream) throws IOException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static j0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static j0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static j0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (j0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}

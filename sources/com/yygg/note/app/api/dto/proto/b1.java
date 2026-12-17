package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b1 extends com.google.protobuf.l0 implements c1 {
    private static final b1 DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 7;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int IMAGE_ID_FIELD_NUMBER = 2;
    public static final int KEYWORDS_FIELD_NUMBER = 4;
    public static final int ORDER_FIELD_NUMBER = 3;
    private static volatile e2 PARSER = null;
    public static final int SIZE_IN_BYTES_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 6;
    private int height_;
    private String id_ = "";
    private String imageId_ = "";
    private com.google.protobuf.e1 keywords_ = com.google.protobuf.l0.emptyProtobufList();
    private int order_;
    private int sizeInBytes_;
    private int width_;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements c1 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllKeywords(Iterable<String> iterable) {
            copyOnWrite();
            ((b1) this.instance).addAllKeywords(iterable);
            return this;
        }

        public a addKeywords(String str) {
            copyOnWrite();
            ((b1) this.instance).addKeywords(str);
            return this;
        }

        public a addKeywordsBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((b1) this.instance).addKeywordsBytes(mVar);
            return this;
        }

        public a clearHeight() {
            copyOnWrite();
            ((b1) this.instance).clearHeight();
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((b1) this.instance).clearId();
            return this;
        }

        public a clearImageId() {
            copyOnWrite();
            ((b1) this.instance).clearImageId();
            return this;
        }

        public a clearKeywords() {
            copyOnWrite();
            ((b1) this.instance).clearKeywords();
            return this;
        }

        public a clearOrder() {
            copyOnWrite();
            ((b1) this.instance).clearOrder();
            return this;
        }

        public a clearSizeInBytes() {
            copyOnWrite();
            ((b1) this.instance).clearSizeInBytes();
            return this;
        }

        public a clearWidth() {
            copyOnWrite();
            ((b1) this.instance).clearWidth();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public int getHeight() {
            return ((b1) this.instance).getHeight();
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public String getId() {
            return ((b1) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public com.google.protobuf.m getIdBytes() {
            return ((b1) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public String getImageId() {
            return ((b1) this.instance).getImageId();
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public com.google.protobuf.m getImageIdBytes() {
            return ((b1) this.instance).getImageIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public String getKeywords(int i11) {
            return ((b1) this.instance).getKeywords(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public com.google.protobuf.m getKeywordsBytes(int i11) {
            return ((b1) this.instance).getKeywordsBytes(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public int getKeywordsCount() {
            return ((b1) this.instance).getKeywordsCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public List<String> getKeywordsList() {
            return Collections.unmodifiableList(((b1) this.instance).getKeywordsList());
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public int getOrder() {
            return ((b1) this.instance).getOrder();
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public int getSizeInBytes() {
            return ((b1) this.instance).getSizeInBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.c1
        public int getWidth() {
            return ((b1) this.instance).getWidth();
        }

        public a setHeight(int i11) {
            copyOnWrite();
            ((b1) this.instance).setHeight(i11);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((b1) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((b1) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setImageId(String str) {
            copyOnWrite();
            ((b1) this.instance).setImageId(str);
            return this;
        }

        public a setImageIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((b1) this.instance).setImageIdBytes(mVar);
            return this;
        }

        public a setKeywords(int i11, String str) {
            copyOnWrite();
            ((b1) this.instance).setKeywords(i11, str);
            return this;
        }

        public a setOrder(int i11) {
            copyOnWrite();
            ((b1) this.instance).setOrder(i11);
            return this;
        }

        public a setSizeInBytes(int i11) {
            copyOnWrite();
            ((b1) this.instance).setSizeInBytes(i11);
            return this;
        }

        public a setWidth(int i11) {
            copyOnWrite();
            ((b1) this.instance).setWidth(i11);
            return this;
        }

        private a() {
            super(b1.DEFAULT_INSTANCE);
        }
    }

    static {
        b1 b1Var = new b1();
        DEFAULT_INSTANCE = b1Var;
        com.google.protobuf.l0.registerDefaultInstance(b1.class, b1Var);
    }

    private b1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllKeywords(Iterable<String> iterable) {
        ensureKeywordsIsMutable();
        com.google.protobuf.c.addAll(iterable, this.keywords_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addKeywords(String str) {
        str.getClass();
        ensureKeywordsIsMutable();
        this.keywords_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addKeywordsBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        ensureKeywordsIsMutable();
        this.keywords_.add(mVar.x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeight() {
        this.height_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImageId() {
        this.imageId_ = getDefaultInstance().getImageId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKeywords() {
        this.keywords_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOrder() {
        this.order_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSizeInBytes() {
        this.sizeInBytes_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWidth() {
        this.width_ = 0;
    }

    private void ensureKeywordsIsMutable() {
        com.google.protobuf.e1 e1Var = this.keywords_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.keywords_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static b1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static b1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (b1) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static b1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeight(int i11) {
        this.height_ = i11;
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
    public void setImageId(String str) {
        str.getClass();
        this.imageId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageIdBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.imageId_ = mVar.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeywords(int i11, String str) {
        str.getClass();
        ensureKeywordsIsMutable();
        this.keywords_.set(i11, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrder(int i11) {
        this.order_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSizeInBytes(int i11) {
        this.sizeInBytes_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWidth(int i11) {
        this.width_ = i11;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004Ț\u0005\u0004\u0006\u0004\u0007\u0004", new Object[]{"id_", "imageId_", "order_", "keywords_", "sizeInBytes_", "width_", "height_"});
            case 3:
                return new b1();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (b1.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.c1
    public int getHeight() {
        return this.height_;
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public String getImageId() {
        return this.imageId_;
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public com.google.protobuf.m getImageIdBytes() {
        return com.google.protobuf.m.g(this.imageId_);
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public String getKeywords(int i11) {
        return (String) this.keywords_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public com.google.protobuf.m getKeywordsBytes(int i11) {
        return com.google.protobuf.m.g((String) this.keywords_.get(i11));
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public int getKeywordsCount() {
        return this.keywords_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public List<String> getKeywordsList() {
        return this.keywords_;
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public int getOrder() {
        return this.order_;
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public int getSizeInBytes() {
        return this.sizeInBytes_;
    }

    @Override // com.yygg.note.app.api.dto.proto.c1
    public int getWidth() {
        return this.width_;
    }

    public static a newBuilder(b1 b1Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(b1Var);
    }

    public static b1 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (b1) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static b1 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static b1 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static b1 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static b1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static b1 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static b1 parseFrom(InputStream inputStream) throws IOException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static b1 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static b1 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static b1 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (b1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}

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
public final class d1 extends com.google.protobuf.l0 implements e1 {
    private static final d1 DEFAULT_INSTANCE;
    public static final int KEYWORDS_FIELD_NUMBER = 2;
    public static final int PACK_FIELD_NUMBER = 1;
    private static volatile e2 PARSER = null;
    public static final int STICKERS_FIELD_NUMBER = 4;
    public static final int ZIP_URL_FIELD_NUMBER = 3;
    private int bitField0_;
    private f1 pack_;
    private com.google.protobuf.e1 keywords_ = com.google.protobuf.l0.emptyProtobufList();
    private String zipUrl_ = "";
    private com.google.protobuf.e1 stickers_ = com.google.protobuf.l0.emptyProtobufList();

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements e1 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllKeywords(Iterable<String> iterable) {
            copyOnWrite();
            ((d1) this.instance).addAllKeywords(iterable);
            return this;
        }

        public a addAllStickers(Iterable<? extends b1> iterable) {
            copyOnWrite();
            ((d1) this.instance).addAllStickers(iterable);
            return this;
        }

        public a addKeywords(String str) {
            copyOnWrite();
            ((d1) this.instance).addKeywords(str);
            return this;
        }

        public a addKeywordsBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((d1) this.instance).addKeywordsBytes(mVar);
            return this;
        }

        public a addStickers(b1 b1Var) {
            copyOnWrite();
            ((d1) this.instance).addStickers(b1Var);
            return this;
        }

        public a clearKeywords() {
            copyOnWrite();
            ((d1) this.instance).clearKeywords();
            return this;
        }

        public a clearPack() {
            copyOnWrite();
            ((d1) this.instance).clearPack();
            return this;
        }

        public a clearStickers() {
            copyOnWrite();
            ((d1) this.instance).clearStickers();
            return this;
        }

        public a clearZipUrl() {
            copyOnWrite();
            ((d1) this.instance).clearZipUrl();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public String getKeywords(int i11) {
            return ((d1) this.instance).getKeywords(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public com.google.protobuf.m getKeywordsBytes(int i11) {
            return ((d1) this.instance).getKeywordsBytes(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public int getKeywordsCount() {
            return ((d1) this.instance).getKeywordsCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public List<String> getKeywordsList() {
            return Collections.unmodifiableList(((d1) this.instance).getKeywordsList());
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public f1 getPack() {
            return ((d1) this.instance).getPack();
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public b1 getStickers(int i11) {
            return ((d1) this.instance).getStickers(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public int getStickersCount() {
            return ((d1) this.instance).getStickersCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public List<b1> getStickersList() {
            return Collections.unmodifiableList(((d1) this.instance).getStickersList());
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public String getZipUrl() {
            return ((d1) this.instance).getZipUrl();
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public com.google.protobuf.m getZipUrlBytes() {
            return ((d1) this.instance).getZipUrlBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.e1
        public boolean hasPack() {
            return ((d1) this.instance).hasPack();
        }

        public a mergePack(f1 f1Var) {
            copyOnWrite();
            ((d1) this.instance).mergePack(f1Var);
            return this;
        }

        public a removeStickers(int i11) {
            copyOnWrite();
            ((d1) this.instance).removeStickers(i11);
            return this;
        }

        public a setKeywords(int i11, String str) {
            copyOnWrite();
            ((d1) this.instance).setKeywords(i11, str);
            return this;
        }

        public a setPack(f1 f1Var) {
            copyOnWrite();
            ((d1) this.instance).setPack(f1Var);
            return this;
        }

        public a setStickers(int i11, b1 b1Var) {
            copyOnWrite();
            ((d1) this.instance).setStickers(i11, b1Var);
            return this;
        }

        public a setZipUrl(String str) {
            copyOnWrite();
            ((d1) this.instance).setZipUrl(str);
            return this;
        }

        public a setZipUrlBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((d1) this.instance).setZipUrlBytes(mVar);
            return this;
        }

        private a() {
            super(d1.DEFAULT_INSTANCE);
        }

        public a addStickers(int i11, b1 b1Var) {
            copyOnWrite();
            ((d1) this.instance).addStickers(i11, b1Var);
            return this;
        }

        public a setPack(f1.a aVar) {
            copyOnWrite();
            ((d1) this.instance).setPack((f1) aVar.m19build());
            return this;
        }

        public a setStickers(int i11, b1.a aVar) {
            copyOnWrite();
            ((d1) this.instance).setStickers(i11, (b1) aVar.m19build());
            return this;
        }

        public a addStickers(b1.a aVar) {
            copyOnWrite();
            ((d1) this.instance).addStickers((b1) aVar.m19build());
            return this;
        }

        public a addStickers(int i11, b1.a aVar) {
            copyOnWrite();
            ((d1) this.instance).addStickers(i11, (b1) aVar.m19build());
            return this;
        }
    }

    static {
        d1 d1Var = new d1();
        DEFAULT_INSTANCE = d1Var;
        com.google.protobuf.l0.registerDefaultInstance(d1.class, d1Var);
    }

    private d1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllKeywords(Iterable<String> iterable) {
        ensureKeywordsIsMutable();
        com.google.protobuf.c.addAll(iterable, this.keywords_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllStickers(Iterable<? extends b1> iterable) {
        ensureStickersIsMutable();
        com.google.protobuf.c.addAll(iterable, this.stickers_);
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
    public void addStickers(b1 b1Var) {
        b1Var.getClass();
        ensureStickersIsMutable();
        this.stickers_.add(b1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKeywords() {
        this.keywords_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPack() {
        this.pack_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStickers() {
        this.stickers_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearZipUrl() {
        this.zipUrl_ = getDefaultInstance().getZipUrl();
    }

    private void ensureKeywordsIsMutable() {
        com.google.protobuf.e1 e1Var = this.keywords_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.keywords_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    private void ensureStickersIsMutable() {
        com.google.protobuf.e1 e1Var = this.stickers_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.stickers_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static d1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePack(f1 f1Var) {
        f1Var.getClass();
        f1 f1Var2 = this.pack_;
        if (f1Var2 == null || f1Var2 == f1.getDefaultInstance()) {
            this.pack_ = f1Var;
        } else {
            this.pack_ = (f1) ((f1.a) f1.newBuilder(this.pack_).mergeFrom((com.google.protobuf.l0) f1Var)).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static d1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (d1) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static d1 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeStickers(int i11) {
        ensureStickersIsMutable();
        this.stickers_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeywords(int i11, String str) {
        str.getClass();
        ensureKeywordsIsMutable();
        this.keywords_.set(i11, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPack(f1 f1Var) {
        f1Var.getClass();
        this.pack_ = f1Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStickers(int i11, b1 b1Var) {
        b1Var.getClass();
        ensureStickersIsMutable();
        this.stickers_.set(i11, b1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setZipUrl(String str) {
        str.getClass();
        this.zipUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setZipUrlBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.zipUrl_ = mVar.x();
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002Ț\u0003Ȉ\u0004\u001b", new Object[]{"bitField0_", "pack_", "keywords_", "zipUrl_", "stickers_", b1.class});
            case 3:
                return new d1();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (d1.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.e1
    public String getKeywords(int i11) {
        return (String) this.keywords_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public com.google.protobuf.m getKeywordsBytes(int i11) {
        return com.google.protobuf.m.g((String) this.keywords_.get(i11));
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public int getKeywordsCount() {
        return this.keywords_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public List<String> getKeywordsList() {
        return this.keywords_;
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public f1 getPack() {
        f1 defaultInstance = this.pack_;
        if (defaultInstance == null) {
            defaultInstance = f1.getDefaultInstance();
        }
        return defaultInstance;
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public b1 getStickers(int i11) {
        return (b1) this.stickers_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public int getStickersCount() {
        return this.stickers_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public List<b1> getStickersList() {
        return this.stickers_;
    }

    public c1 getStickersOrBuilder(int i11) {
        return (c1) this.stickers_.get(i11);
    }

    public List<? extends c1> getStickersOrBuilderList() {
        return this.stickers_;
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public String getZipUrl() {
        return this.zipUrl_;
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public com.google.protobuf.m getZipUrlBytes() {
        return com.google.protobuf.m.g(this.zipUrl_);
    }

    @Override // com.yygg.note.app.api.dto.proto.e1
    public boolean hasPack() {
        return (this.bitField0_ & 1) != 0;
    }

    public static a newBuilder(d1 d1Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(d1Var);
    }

    public static d1 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (d1) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static d1 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static d1 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addStickers(int i11, b1 b1Var) {
        b1Var.getClass();
        ensureStickersIsMutable();
        this.stickers_.add(i11, b1Var);
    }

    public static d1 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static d1 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static d1 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static d1 parseFrom(InputStream inputStream) throws IOException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static d1 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static d1 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static d1 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (d1) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}

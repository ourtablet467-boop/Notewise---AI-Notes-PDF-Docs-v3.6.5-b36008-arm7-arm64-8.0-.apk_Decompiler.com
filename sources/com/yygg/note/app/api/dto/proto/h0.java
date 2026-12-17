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
public final class h0 extends com.google.protobuf.l0 implements i0 {
    private static final h0 DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 3;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile e2 PARSER = null;
    public static final int TEMPLATE_PREVIEWS_FIELD_NUMBER = 4;
    private String id_ = "";
    private String name_ = "";
    private String description_ = "";
    private com.google.protobuf.e1 templatePreviews_ = com.google.protobuf.l0.emptyProtobufList();

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements i0 {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllTemplatePreviews(Iterable<? extends j0> iterable) {
            copyOnWrite();
            ((h0) this.instance).addAllTemplatePreviews(iterable);
            return this;
        }

        public a addTemplatePreviews(j0 j0Var) {
            copyOnWrite();
            ((h0) this.instance).addTemplatePreviews(j0Var);
            return this;
        }

        public a clearDescription() {
            copyOnWrite();
            ((h0) this.instance).clearDescription();
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((h0) this.instance).clearId();
            return this;
        }

        public a clearName() {
            copyOnWrite();
            ((h0) this.instance).clearName();
            return this;
        }

        public a clearTemplatePreviews() {
            copyOnWrite();
            ((h0) this.instance).clearTemplatePreviews();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public String getDescription() {
            return ((h0) this.instance).getDescription();
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public com.google.protobuf.m getDescriptionBytes() {
            return ((h0) this.instance).getDescriptionBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public String getId() {
            return ((h0) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public com.google.protobuf.m getIdBytes() {
            return ((h0) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public String getName() {
            return ((h0) this.instance).getName();
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public com.google.protobuf.m getNameBytes() {
            return ((h0) this.instance).getNameBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public j0 getTemplatePreviews(int i11) {
            return ((h0) this.instance).getTemplatePreviews(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public int getTemplatePreviewsCount() {
            return ((h0) this.instance).getTemplatePreviewsCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.i0
        public List<j0> getTemplatePreviewsList() {
            return Collections.unmodifiableList(((h0) this.instance).getTemplatePreviewsList());
        }

        public a removeTemplatePreviews(int i11) {
            copyOnWrite();
            ((h0) this.instance).removeTemplatePreviews(i11);
            return this;
        }

        public a setDescription(String str) {
            copyOnWrite();
            ((h0) this.instance).setDescription(str);
            return this;
        }

        public a setDescriptionBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((h0) this.instance).setDescriptionBytes(mVar);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((h0) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((h0) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setName(String str) {
            copyOnWrite();
            ((h0) this.instance).setName(str);
            return this;
        }

        public a setNameBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((h0) this.instance).setNameBytes(mVar);
            return this;
        }

        public a setTemplatePreviews(int i11, j0 j0Var) {
            copyOnWrite();
            ((h0) this.instance).setTemplatePreviews(i11, j0Var);
            return this;
        }

        private a() {
            super(h0.DEFAULT_INSTANCE);
        }

        public a addTemplatePreviews(int i11, j0 j0Var) {
            copyOnWrite();
            ((h0) this.instance).addTemplatePreviews(i11, j0Var);
            return this;
        }

        public a setTemplatePreviews(int i11, j0.a aVar) {
            copyOnWrite();
            ((h0) this.instance).setTemplatePreviews(i11, (j0) aVar.m19build());
            return this;
        }

        public a addTemplatePreviews(j0.a aVar) {
            copyOnWrite();
            ((h0) this.instance).addTemplatePreviews((j0) aVar.m19build());
            return this;
        }

        public a addTemplatePreviews(int i11, j0.a aVar) {
            copyOnWrite();
            ((h0) this.instance).addTemplatePreviews(i11, (j0) aVar.m19build());
            return this;
        }
    }

    static {
        h0 h0Var = new h0();
        DEFAULT_INSTANCE = h0Var;
        com.google.protobuf.l0.registerDefaultInstance(h0.class, h0Var);
    }

    private h0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllTemplatePreviews(Iterable<? extends j0> iterable) {
        ensureTemplatePreviewsIsMutable();
        com.google.protobuf.c.addAll(iterable, this.templatePreviews_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTemplatePreviews(j0 j0Var) {
        j0Var.getClass();
        ensureTemplatePreviewsIsMutable();
        this.templatePreviews_.add(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTemplatePreviews() {
        this.templatePreviews_ = com.google.protobuf.l0.emptyProtobufList();
    }

    private void ensureTemplatePreviewsIsMutable() {
        com.google.protobuf.e1 e1Var = this.templatePreviews_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.templatePreviews_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static h0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static h0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (h0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static h0 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTemplatePreviews(int i11) {
        ensureTemplatePreviewsIsMutable();
        this.templatePreviews_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescription(String str) {
        str.getClass();
        this.description_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescriptionBytes(com.google.protobuf.m mVar) {
        com.google.protobuf.c.checkByteStringIsUtf8(mVar);
        this.description_ = mVar.x();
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
    public void setTemplatePreviews(int i11, j0 j0Var) {
        j0Var.getClass();
        ensureTemplatePreviewsIsMutable();
        this.templatePreviews_.set(i11, j0Var);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u001b", new Object[]{"id_", "name_", "description_", "templatePreviews_", j0.class});
            case 3:
                return new h0();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (h0.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.i0
    public String getDescription() {
        return this.description_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i0
    public com.google.protobuf.m getDescriptionBytes() {
        return com.google.protobuf.m.g(this.description_);
    }

    @Override // com.yygg.note.app.api.dto.proto.i0
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i0
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.i0
    public String getName() {
        return this.name_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i0
    public com.google.protobuf.m getNameBytes() {
        return com.google.protobuf.m.g(this.name_);
    }

    @Override // com.yygg.note.app.api.dto.proto.i0
    public j0 getTemplatePreviews(int i11) {
        return (j0) this.templatePreviews_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.i0
    public int getTemplatePreviewsCount() {
        return this.templatePreviews_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.i0
    public List<j0> getTemplatePreviewsList() {
        return this.templatePreviews_;
    }

    public k0 getTemplatePreviewsOrBuilder(int i11) {
        return (k0) this.templatePreviews_.get(i11);
    }

    public List<? extends k0> getTemplatePreviewsOrBuilderList() {
        return this.templatePreviews_;
    }

    public static a newBuilder(h0 h0Var) {
        return (a) DEFAULT_INSTANCE.createBuilder(h0Var);
    }

    public static h0 parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (h0) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static h0 parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static h0 parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTemplatePreviews(int i11, j0 j0Var) {
        j0Var.getClass();
        ensureTemplatePreviewsIsMutable();
        this.templatePreviews_.add(i11, j0Var);
    }

    public static h0 parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static h0 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static h0 parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static h0 parseFrom(InputStream inputStream) throws IOException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static h0 parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static h0 parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static h0 parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (h0) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}

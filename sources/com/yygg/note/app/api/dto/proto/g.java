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
public final class g extends com.google.protobuf.l0 implements i {
    public static final int ANSWER_FIELD_NUMBER = 2;
    private static final g DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile e2 PARSER;
    private String id_ = "";
    private com.google.protobuf.e1 answer_ = com.google.protobuf.l0.emptyProtobufList();

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements i {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllAnswer(Iterable<? extends b> iterable) {
            copyOnWrite();
            ((g) this.instance).addAllAnswer(iterable);
            return this;
        }

        public a addAnswer(b bVar) {
            copyOnWrite();
            ((g) this.instance).addAnswer(bVar);
            return this;
        }

        public a clearAnswer() {
            copyOnWrite();
            ((g) this.instance).clearAnswer();
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((g) this.instance).clearId();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.i
        public b getAnswer(int i11) {
            return ((g) this.instance).getAnswer(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.i
        public int getAnswerCount() {
            return ((g) this.instance).getAnswerCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.i
        public List<b> getAnswerList() {
            return Collections.unmodifiableList(((g) this.instance).getAnswerList());
        }

        @Override // com.yygg.note.app.api.dto.proto.i
        public String getId() {
            return ((g) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.i
        public com.google.protobuf.m getIdBytes() {
            return ((g) this.instance).getIdBytes();
        }

        public a removeAnswer(int i11) {
            copyOnWrite();
            ((g) this.instance).removeAnswer(i11);
            return this;
        }

        public a setAnswer(int i11, b bVar) {
            copyOnWrite();
            ((g) this.instance).setAnswer(i11, bVar);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((g) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((g) this.instance).setIdBytes(mVar);
            return this;
        }

        private a() {
            super(g.DEFAULT_INSTANCE);
        }

        public a addAnswer(int i11, b bVar) {
            copyOnWrite();
            ((g) this.instance).addAnswer(i11, bVar);
            return this;
        }

        public a setAnswer(int i11, b.a aVar) {
            copyOnWrite();
            ((g) this.instance).setAnswer(i11, (b) aVar.m19build());
            return this;
        }

        public a addAnswer(b.a aVar) {
            copyOnWrite();
            ((g) this.instance).addAnswer((b) aVar.m19build());
            return this;
        }

        public a addAnswer(int i11, b.a aVar) {
            copyOnWrite();
            ((g) this.instance).addAnswer(i11, (b) aVar.m19build());
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class b extends com.google.protobuf.l0 implements h {
        private static final b DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 1;
        private static volatile e2 PARSER = null;
        public static final int SELECTED_ANSWER_INDEX_FIELD_NUMBER = 2;
        public static final int SKIPPED_FIELD_NUMBER = 3;
        private String id_ = "";
        private int selectedAnswerIndex_;
        private boolean skipped_;

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class a extends com.google.protobuf.g0 implements h {
            public /* synthetic */ a(int i11) {
                this();
            }

            public a clearId() {
                copyOnWrite();
                ((b) this.instance).clearId();
                return this;
            }

            public a clearSelectedAnswerIndex() {
                copyOnWrite();
                ((b) this.instance).clearSelectedAnswerIndex();
                return this;
            }

            public a clearSkipped() {
                copyOnWrite();
                ((b) this.instance).clearSkipped();
                return this;
            }

            @Override // com.yygg.note.app.api.dto.proto.h
            public String getId() {
                return ((b) this.instance).getId();
            }

            @Override // com.yygg.note.app.api.dto.proto.h
            public com.google.protobuf.m getIdBytes() {
                return ((b) this.instance).getIdBytes();
            }

            @Override // com.yygg.note.app.api.dto.proto.h
            public int getSelectedAnswerIndex() {
                return ((b) this.instance).getSelectedAnswerIndex();
            }

            @Override // com.yygg.note.app.api.dto.proto.h
            public boolean getSkipped() {
                return ((b) this.instance).getSkipped();
            }

            public a setId(String str) {
                copyOnWrite();
                ((b) this.instance).setId(str);
                return this;
            }

            public a setIdBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((b) this.instance).setIdBytes(mVar);
                return this;
            }

            public a setSelectedAnswerIndex(int i11) {
                copyOnWrite();
                ((b) this.instance).setSelectedAnswerIndex(i11);
                return this;
            }

            public a setSkipped(boolean z5) {
                copyOnWrite();
                ((b) this.instance).setSkipped(z5);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            com.google.protobuf.l0.registerDefaultInstance(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = getDefaultInstance().getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSelectedAnswerIndex() {
            this.selectedAnswerIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSkipped() {
            this.skipped_ = false;
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static b parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (b) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static e2 parser() {
            return DEFAULT_INSTANCE.getParserForType();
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
        public void setSelectedAnswerIndex(int i11) {
            this.selectedAnswerIndex_ = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSkipped(boolean z5) {
            this.skipped_ = z5;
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
                    return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0007", new Object[]{"id_", "selectedAnswerIndex_", "skipped_"});
                case 3:
                    return new b();
                case 4:
                    return new a(0);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    e2 e2Var = PARSER;
                    if (e2Var != null) {
                        return e2Var;
                    }
                    synchronized (b.class) {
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

        @Override // com.yygg.note.app.api.dto.proto.h
        public String getId() {
            return this.id_;
        }

        @Override // com.yygg.note.app.api.dto.proto.h
        public com.google.protobuf.m getIdBytes() {
            return com.google.protobuf.m.g(this.id_);
        }

        @Override // com.yygg.note.app.api.dto.proto.h
        public int getSelectedAnswerIndex() {
            return this.selectedAnswerIndex_;
        }

        @Override // com.yygg.note.app.api.dto.proto.h
        public boolean getSkipped() {
            return this.skipped_;
        }

        public static a newBuilder(b bVar) {
            return (a) DEFAULT_INSTANCE.createBuilder(bVar);
        }

        public static b parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
            return (b) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
        }

        public static b parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
        }

        public static b parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
        }

        public static b parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
        }

        public static b parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static b parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
        }

        public static b parseFrom(InputStream inputStream) throws IOException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
        }

        public static b parseFrom(com.google.protobuf.r rVar) throws IOException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
        }

        public static b parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
            return (b) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
        }
    }

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        com.google.protobuf.l0.registerDefaultInstance(g.class, gVar);
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAnswer(Iterable<? extends b> iterable) {
        ensureAnswerIsMutable();
        com.google.protobuf.c.addAll(iterable, this.answer_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAnswer(b bVar) {
        bVar.getClass();
        ensureAnswerIsMutable();
        this.answer_.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAnswer() {
        this.answer_ = com.google.protobuf.l0.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    private void ensureAnswerIsMutable() {
        com.google.protobuf.e1 e1Var = this.answer_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.answer_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static g getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static g parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (g) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static g parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAnswer(int i11) {
        ensureAnswerIsMutable();
        this.answer_.remove(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnswer(int i11, b bVar) {
        bVar.getClass();
        ensureAnswerIsMutable();
        this.answer_.set(i11, bVar);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"id_", "answer_", b.class});
            case 3:
                return new g();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (g.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.i
    public b getAnswer(int i11) {
        return (b) this.answer_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.i
    public int getAnswerCount() {
        return this.answer_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.i
    public List<b> getAnswerList() {
        return this.answer_;
    }

    public h getAnswerOrBuilder(int i11) {
        return (h) this.answer_.get(i11);
    }

    public List<? extends h> getAnswerOrBuilderList() {
        return this.answer_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.i
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    public static a newBuilder(g gVar) {
        return (a) DEFAULT_INSTANCE.createBuilder(gVar);
    }

    public static g parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (g) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static g parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static g parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAnswer(int i11, b bVar) {
        bVar.getClass();
        ensureAnswerIsMutable();
        this.answer_.add(i11, bVar);
    }

    public static g parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static g parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static g parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static g parseFrom(InputStream inputStream) throws IOException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static g parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static g parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static g parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (g) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}

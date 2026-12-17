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
public final class e extends com.google.protobuf.l0 implements m {
    private static final e DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile e2 PARSER = null;
    public static final int QUESTION_FIELD_NUMBER = 2;
    private String id_ = "";
    private com.google.protobuf.e1 question_ = com.google.protobuf.l0.emptyProtobufList();

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements m {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a addAllQuestion(Iterable<? extends b> iterable) {
            copyOnWrite();
            ((e) this.instance).addAllQuestion(iterable);
            return this;
        }

        public a addQuestion(b bVar) {
            copyOnWrite();
            ((e) this.instance).addQuestion(bVar);
            return this;
        }

        public a clearId() {
            copyOnWrite();
            ((e) this.instance).clearId();
            return this;
        }

        public a clearQuestion() {
            copyOnWrite();
            ((e) this.instance).clearQuestion();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.m
        public String getId() {
            return ((e) this.instance).getId();
        }

        @Override // com.yygg.note.app.api.dto.proto.m
        public com.google.protobuf.m getIdBytes() {
            return ((e) this.instance).getIdBytes();
        }

        @Override // com.yygg.note.app.api.dto.proto.m
        public b getQuestion(int i11) {
            return ((e) this.instance).getQuestion(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.m
        public int getQuestionCount() {
            return ((e) this.instance).getQuestionCount();
        }

        @Override // com.yygg.note.app.api.dto.proto.m
        public List<b> getQuestionList() {
            return Collections.unmodifiableList(((e) this.instance).getQuestionList());
        }

        public a removeQuestion(int i11) {
            copyOnWrite();
            ((e) this.instance).removeQuestion(i11);
            return this;
        }

        public a setId(String str) {
            copyOnWrite();
            ((e) this.instance).setId(str);
            return this;
        }

        public a setIdBytes(com.google.protobuf.m mVar) {
            copyOnWrite();
            ((e) this.instance).setIdBytes(mVar);
            return this;
        }

        public a setQuestion(int i11, b bVar) {
            copyOnWrite();
            ((e) this.instance).setQuestion(i11, bVar);
            return this;
        }

        private a() {
            super(e.DEFAULT_INSTANCE);
        }

        public a addQuestion(int i11, b bVar) {
            copyOnWrite();
            ((e) this.instance).addQuestion(i11, bVar);
            return this;
        }

        public a setQuestion(int i11, b.a aVar) {
            copyOnWrite();
            ((e) this.instance).setQuestion(i11, (b) aVar.m19build());
            return this;
        }

        public a addQuestion(b.a aVar) {
            copyOnWrite();
            ((e) this.instance).addQuestion((b) aVar.m19build());
            return this;
        }

        public a addQuestion(int i11, b.a aVar) {
            copyOnWrite();
            ((e) this.instance).addQuestion(i11, (b) aVar.m19build());
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class b extends com.google.protobuf.l0 implements f {
        public static final int CORRECT_ANSWER_INDEX_FIELD_NUMBER = 4;
        private static final b DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile e2 PARSER = null;
        public static final int STEM_FIELD_NUMBER = 2;
        private int correctAnswerIndex_;
        private String id_ = "";
        private String stem_ = "";
        private com.google.protobuf.e1 options_ = com.google.protobuf.l0.emptyProtobufList();

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class a extends com.google.protobuf.g0 implements f {
            public /* synthetic */ a(int i11) {
                this();
            }

            public a addAllOptions(Iterable<String> iterable) {
                copyOnWrite();
                ((b) this.instance).addAllOptions(iterable);
                return this;
            }

            public a addOptions(String str) {
                copyOnWrite();
                ((b) this.instance).addOptions(str);
                return this;
            }

            public a addOptionsBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((b) this.instance).addOptionsBytes(mVar);
                return this;
            }

            public a clearCorrectAnswerIndex() {
                copyOnWrite();
                ((b) this.instance).clearCorrectAnswerIndex();
                return this;
            }

            public a clearId() {
                copyOnWrite();
                ((b) this.instance).clearId();
                return this;
            }

            public a clearOptions() {
                copyOnWrite();
                ((b) this.instance).clearOptions();
                return this;
            }

            public a clearStem() {
                copyOnWrite();
                ((b) this.instance).clearStem();
                return this;
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public int getCorrectAnswerIndex() {
                return ((b) this.instance).getCorrectAnswerIndex();
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public String getId() {
                return ((b) this.instance).getId();
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public com.google.protobuf.m getIdBytes() {
                return ((b) this.instance).getIdBytes();
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public String getOptions(int i11) {
                return ((b) this.instance).getOptions(i11);
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public com.google.protobuf.m getOptionsBytes(int i11) {
                return ((b) this.instance).getOptionsBytes(i11);
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public int getOptionsCount() {
                return ((b) this.instance).getOptionsCount();
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public List<String> getOptionsList() {
                return Collections.unmodifiableList(((b) this.instance).getOptionsList());
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public String getStem() {
                return ((b) this.instance).getStem();
            }

            @Override // com.yygg.note.app.api.dto.proto.f
            public com.google.protobuf.m getStemBytes() {
                return ((b) this.instance).getStemBytes();
            }

            public a setCorrectAnswerIndex(int i11) {
                copyOnWrite();
                ((b) this.instance).setCorrectAnswerIndex(i11);
                return this;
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

            public a setOptions(int i11, String str) {
                copyOnWrite();
                ((b) this.instance).setOptions(i11, str);
                return this;
            }

            public a setStem(String str) {
                copyOnWrite();
                ((b) this.instance).setStem(str);
                return this;
            }

            public a setStemBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((b) this.instance).setStemBytes(mVar);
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
        public void addAllOptions(Iterable<String> iterable) {
            ensureOptionsIsMutable();
            com.google.protobuf.c.addAll(iterable, this.options_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOptions(String str) {
            str.getClass();
            ensureOptionsIsMutable();
            this.options_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addOptionsBytes(com.google.protobuf.m mVar) {
            com.google.protobuf.c.checkByteStringIsUtf8(mVar);
            ensureOptionsIsMutable();
            this.options_.add(mVar.x());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCorrectAnswerIndex() {
            this.correctAnswerIndex_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = getDefaultInstance().getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = com.google.protobuf.l0.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStem() {
            this.stem_ = getDefaultInstance().getStem();
        }

        private void ensureOptionsIsMutable() {
            com.google.protobuf.e1 e1Var = this.options_;
            if (!((com.google.protobuf.d) e1Var).f9816b) {
                this.options_ = com.google.protobuf.l0.mutableCopy(e1Var);
            }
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
        public void setCorrectAnswerIndex(int i11) {
            this.correctAnswerIndex_ = i11;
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
        public void setOptions(int i11, String str) {
            str.getClass();
            ensureOptionsIsMutable();
            this.options_.set(i11, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStem(String str) {
            str.getClass();
            this.stem_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStemBytes(com.google.protobuf.m mVar) {
            com.google.protobuf.c.checkByteStringIsUtf8(mVar);
            this.stem_ = mVar.x();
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
                    return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ț\u0004\u0004", new Object[]{"id_", "stem_", "options_", "correctAnswerIndex_"});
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

        @Override // com.yygg.note.app.api.dto.proto.f
        public int getCorrectAnswerIndex() {
            return this.correctAnswerIndex_;
        }

        @Override // com.yygg.note.app.api.dto.proto.f
        public String getId() {
            return this.id_;
        }

        @Override // com.yygg.note.app.api.dto.proto.f
        public com.google.protobuf.m getIdBytes() {
            return com.google.protobuf.m.g(this.id_);
        }

        @Override // com.yygg.note.app.api.dto.proto.f
        public String getOptions(int i11) {
            return (String) this.options_.get(i11);
        }

        @Override // com.yygg.note.app.api.dto.proto.f
        public com.google.protobuf.m getOptionsBytes(int i11) {
            return com.google.protobuf.m.g((String) this.options_.get(i11));
        }

        @Override // com.yygg.note.app.api.dto.proto.f
        public int getOptionsCount() {
            return this.options_.size();
        }

        @Override // com.yygg.note.app.api.dto.proto.f
        public List<String> getOptionsList() {
            return this.options_;
        }

        @Override // com.yygg.note.app.api.dto.proto.f
        public String getStem() {
            return this.stem_;
        }

        @Override // com.yygg.note.app.api.dto.proto.f
        public com.google.protobuf.m getStemBytes() {
            return com.google.protobuf.m.g(this.stem_);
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
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        com.google.protobuf.l0.registerDefaultInstance(e.class, eVar);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllQuestion(Iterable<? extends b> iterable) {
        ensureQuestionIsMutable();
        com.google.protobuf.c.addAll(iterable, this.question_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addQuestion(b bVar) {
        bVar.getClass();
        ensureQuestionIsMutable();
        this.question_.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQuestion() {
        this.question_ = com.google.protobuf.l0.emptyProtobufList();
    }

    private void ensureQuestionIsMutable() {
        com.google.protobuf.e1 e1Var = this.question_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            this.question_ = com.google.protobuf.l0.mutableCopy(e1Var);
        }
    }

    public static e getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static e parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (e) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static e parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeQuestion(int i11) {
        ensureQuestionIsMutable();
        this.question_.remove(i11);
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
    public void setQuestion(int i11, b bVar) {
        bVar.getClass();
        ensureQuestionIsMutable();
        this.question_.set(i11, bVar);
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"id_", "question_", b.class});
            case 3:
                return new e();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (e.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.m
    public String getId() {
        return this.id_;
    }

    @Override // com.yygg.note.app.api.dto.proto.m
    public com.google.protobuf.m getIdBytes() {
        return com.google.protobuf.m.g(this.id_);
    }

    @Override // com.yygg.note.app.api.dto.proto.m
    public b getQuestion(int i11) {
        return (b) this.question_.get(i11);
    }

    @Override // com.yygg.note.app.api.dto.proto.m
    public int getQuestionCount() {
        return this.question_.size();
    }

    @Override // com.yygg.note.app.api.dto.proto.m
    public List<b> getQuestionList() {
        return this.question_;
    }

    public f getQuestionOrBuilder(int i11) {
        return (f) this.question_.get(i11);
    }

    public List<? extends f> getQuestionOrBuilderList() {
        return this.question_;
    }

    public static a newBuilder(e eVar) {
        return (a) DEFAULT_INSTANCE.createBuilder(eVar);
    }

    public static e parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (e) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static e parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static e parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addQuestion(int i11, b bVar) {
        bVar.getClass();
        ensureQuestionIsMutable();
        this.question_.add(i11, bVar);
    }

    public static e parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static e parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static e parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static e parseFrom(InputStream inputStream) throws IOException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static e parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static e parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static e parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (e) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}

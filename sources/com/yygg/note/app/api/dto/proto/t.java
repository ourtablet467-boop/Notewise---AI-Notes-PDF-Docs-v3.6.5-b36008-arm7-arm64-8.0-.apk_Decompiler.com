package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.protobuf.l0 implements w {
    public static final int ACTION_FIELD_NUMBER = 3;
    private static final t DEFAULT_INSTANCE;
    public static final int FILE_FIELD_NUMBER = 2;
    public static final int MCQ_ANSWER_FIELD_NUMBER = 5;
    public static final int MCQ_EVALUATION_FIELD_NUMBER = 6;
    public static final int MCQ_QUIZ_FIELD_NUMBER = 4;
    private static volatile e2 PARSER = null;
    public static final int PODCAST_FIELD_NUMBER = 7;
    public static final int TEXT_FIELD_NUMBER = 1;
    private int valueCase_ = 0;
    private Object value_;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a extends com.google.protobuf.g0 implements w {
        public /* synthetic */ a(int i11) {
            this();
        }

        public a clearAction() {
            copyOnWrite();
            ((t) this.instance).clearAction();
            return this;
        }

        public a clearFile() {
            copyOnWrite();
            ((t) this.instance).clearFile();
            return this;
        }

        public a clearMcqAnswer() {
            copyOnWrite();
            ((t) this.instance).clearMcqAnswer();
            return this;
        }

        public a clearMcqEvaluation() {
            copyOnWrite();
            ((t) this.instance).clearMcqEvaluation();
            return this;
        }

        public a clearMcqQuiz() {
            copyOnWrite();
            ((t) this.instance).clearMcqQuiz();
            return this;
        }

        public a clearPodcast() {
            copyOnWrite();
            ((t) this.instance).clearPodcast();
            return this;
        }

        public a clearText() {
            copyOnWrite();
            ((t) this.instance).clearText();
            return this;
        }

        public a clearValue() {
            copyOnWrite();
            ((t) this.instance).clearValue();
            return this;
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public com.yygg.note.app.api.dto.proto.b getAction() {
            return ((t) this.instance).getAction();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public c getFile() {
            return ((t) this.instance).getFile();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public g getMcqAnswer() {
            return ((t) this.instance).getMcqAnswer();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public j getMcqEvaluation() {
            return ((t) this.instance).getMcqEvaluation();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public e getMcqQuiz() {
            return ((t) this.instance).getMcqQuiz();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public n getPodcast() {
            return ((t) this.instance).getPodcast();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public d getText() {
            return ((t) this.instance).getText();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public b getValueCase() {
            return ((t) this.instance).getValueCase();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public boolean hasAction() {
            return ((t) this.instance).hasAction();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public boolean hasFile() {
            return ((t) this.instance).hasFile();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public boolean hasMcqAnswer() {
            return ((t) this.instance).hasMcqAnswer();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public boolean hasMcqEvaluation() {
            return ((t) this.instance).hasMcqEvaluation();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public boolean hasMcqQuiz() {
            return ((t) this.instance).hasMcqQuiz();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public boolean hasPodcast() {
            return ((t) this.instance).hasPodcast();
        }

        @Override // com.yygg.note.app.api.dto.proto.w
        public boolean hasText() {
            return ((t) this.instance).hasText();
        }

        public a mergeAction(com.yygg.note.app.api.dto.proto.b bVar) {
            copyOnWrite();
            ((t) this.instance).mergeAction(bVar);
            return this;
        }

        public a mergeFile(c cVar) {
            copyOnWrite();
            ((t) this.instance).mergeFile(cVar);
            return this;
        }

        public a mergeMcqAnswer(g gVar) {
            copyOnWrite();
            ((t) this.instance).mergeMcqAnswer(gVar);
            return this;
        }

        public a mergeMcqEvaluation(j jVar) {
            copyOnWrite();
            ((t) this.instance).mergeMcqEvaluation(jVar);
            return this;
        }

        public a mergeMcqQuiz(e eVar) {
            copyOnWrite();
            ((t) this.instance).mergeMcqQuiz(eVar);
            return this;
        }

        public a mergePodcast(n nVar) {
            copyOnWrite();
            ((t) this.instance).mergePodcast(nVar);
            return this;
        }

        public a mergeText(d dVar) {
            copyOnWrite();
            ((t) this.instance).mergeText(dVar);
            return this;
        }

        public a setAction(com.yygg.note.app.api.dto.proto.b bVar) {
            copyOnWrite();
            ((t) this.instance).setAction(bVar);
            return this;
        }

        public a setFile(c cVar) {
            copyOnWrite();
            ((t) this.instance).setFile(cVar);
            return this;
        }

        public a setMcqAnswer(g gVar) {
            copyOnWrite();
            ((t) this.instance).setMcqAnswer(gVar);
            return this;
        }

        public a setMcqEvaluation(j jVar) {
            copyOnWrite();
            ((t) this.instance).setMcqEvaluation(jVar);
            return this;
        }

        public a setMcqQuiz(e eVar) {
            copyOnWrite();
            ((t) this.instance).setMcqQuiz(eVar);
            return this;
        }

        public a setPodcast(n nVar) {
            copyOnWrite();
            ((t) this.instance).setPodcast(nVar);
            return this;
        }

        public a setText(d dVar) {
            copyOnWrite();
            ((t) this.instance).setText(dVar);
            return this;
        }

        private a() {
            super(t.DEFAULT_INSTANCE);
        }

        public a setAction(com.yygg.note.app.api.dto.proto.b.a aVar) {
            copyOnWrite();
            ((t) this.instance).setAction((com.yygg.note.app.api.dto.proto.b) aVar.m19build());
            return this;
        }

        public a setFile(c.a aVar) {
            copyOnWrite();
            ((t) this.instance).setFile((c) aVar.m19build());
            return this;
        }

        public a setMcqAnswer(g.a aVar) {
            copyOnWrite();
            ((t) this.instance).setMcqAnswer((g) aVar.m19build());
            return this;
        }

        public a setMcqEvaluation(j.a aVar) {
            copyOnWrite();
            ((t) this.instance).setMcqEvaluation((j) aVar.m19build());
            return this;
        }

        public a setMcqQuiz(e.a aVar) {
            copyOnWrite();
            ((t) this.instance).setMcqQuiz((e) aVar.m19build());
            return this;
        }

        public a setPodcast(n.a aVar) {
            copyOnWrite();
            ((t) this.instance).setPodcast((n) aVar.m19build());
            return this;
        }

        public a setText(d.a aVar) {
            copyOnWrite();
            ((t) this.instance).setText((d) aVar.m19build());
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public enum b {
        TEXT(1),
        FILE(2),
        ACTION(3),
        MCQ_QUIZ(4),
        MCQ_ANSWER(5),
        MCQ_EVALUATION(6),
        PODCAST(7),
        VALUE_NOT_SET(0);

        private final int value;

        b(int i11) {
            this.value = i11;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public static b forNumber(int i11) {
            switch (i11) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return TEXT;
                case 2:
                    return FILE;
                case 3:
                    return ACTION;
                case 4:
                    return MCQ_QUIZ;
                case 5:
                    return MCQ_ANSWER;
                case 6:
                    return MCQ_EVALUATION;
                case 7:
                    return PODCAST;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static b valueOf(int i11) {
            return forNumber(i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class c extends com.google.protobuf.l0 implements u {
        private static final c DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int MIME_TYPE_FIELD_NUMBER = 2;
        private static volatile e2 PARSER;
        private String id_ = "";
        private String mimeType_ = "";

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class a extends com.google.protobuf.g0 implements u {
            public /* synthetic */ a(int i11) {
                this();
            }

            public a clearId() {
                copyOnWrite();
                ((c) this.instance).clearId();
                return this;
            }

            public a clearMimeType() {
                copyOnWrite();
                ((c) this.instance).clearMimeType();
                return this;
            }

            @Override // com.yygg.note.app.api.dto.proto.u
            public String getId() {
                return ((c) this.instance).getId();
            }

            @Override // com.yygg.note.app.api.dto.proto.u
            public com.google.protobuf.m getIdBytes() {
                return ((c) this.instance).getIdBytes();
            }

            @Override // com.yygg.note.app.api.dto.proto.u
            public String getMimeType() {
                return ((c) this.instance).getMimeType();
            }

            @Override // com.yygg.note.app.api.dto.proto.u
            public com.google.protobuf.m getMimeTypeBytes() {
                return ((c) this.instance).getMimeTypeBytes();
            }

            public a setId(String str) {
                copyOnWrite();
                ((c) this.instance).setId(str);
                return this;
            }

            public a setIdBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((c) this.instance).setIdBytes(mVar);
                return this;
            }

            public a setMimeType(String str) {
                copyOnWrite();
                ((c) this.instance).setMimeType(str);
                return this;
            }

            public a setMimeTypeBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((c) this.instance).setMimeTypeBytes(mVar);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            com.google.protobuf.l0.registerDefaultInstance(c.class, cVar);
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = getDefaultInstance().getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMimeType() {
            this.mimeType_ = getDefaultInstance().getMimeType();
        }

        public static c getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static c parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (c) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static c parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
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
        public void setMimeType(String str) {
            str.getClass();
            this.mimeType_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMimeTypeBytes(com.google.protobuf.m mVar) {
            com.google.protobuf.c.checkByteStringIsUtf8(mVar);
            this.mimeType_ = mVar.x();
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
                    return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"id_", "mimeType_"});
                case 3:
                    return new c();
                case 4:
                    return new a(0);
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

        @Override // com.yygg.note.app.api.dto.proto.u
        public String getId() {
            return this.id_;
        }

        @Override // com.yygg.note.app.api.dto.proto.u
        public com.google.protobuf.m getIdBytes() {
            return com.google.protobuf.m.g(this.id_);
        }

        @Override // com.yygg.note.app.api.dto.proto.u
        public String getMimeType() {
            return this.mimeType_;
        }

        @Override // com.yygg.note.app.api.dto.proto.u
        public com.google.protobuf.m getMimeTypeBytes() {
            return com.google.protobuf.m.g(this.mimeType_);
        }

        public static a newBuilder(c cVar) {
            return (a) DEFAULT_INSTANCE.createBuilder(cVar);
        }

        public static c parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
            return (c) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
        }

        public static c parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
        }

        public static c parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
        }

        public static c parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
        }

        public static c parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static c parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
        }

        public static c parseFrom(InputStream inputStream) throws IOException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static c parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
        }

        public static c parseFrom(com.google.protobuf.r rVar) throws IOException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
        }

        public static c parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
            return (c) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class d extends com.google.protobuf.l0 implements v {
        private static final d DEFAULT_INSTANCE;
        private static volatile e2 PARSER = null;
        public static final int TEXT_FIELD_NUMBER = 2;
        public static final int TYPE_FIELD_NUMBER = 1;
        private String text_ = "";
        private int type_;

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public static final class a extends com.google.protobuf.g0 implements v {
            public /* synthetic */ a(int i11) {
                this();
            }

            public a clearText() {
                copyOnWrite();
                ((d) this.instance).clearText();
                return this;
            }

            public a clearType() {
                copyOnWrite();
                ((d) this.instance).clearType();
                return this;
            }

            @Override // com.yygg.note.app.api.dto.proto.v
            public String getText() {
                return ((d) this.instance).getText();
            }

            @Override // com.yygg.note.app.api.dto.proto.v
            public com.google.protobuf.m getTextBytes() {
                return ((d) this.instance).getTextBytes();
            }

            @Override // com.yygg.note.app.api.dto.proto.v
            public b getType() {
                return ((d) this.instance).getType();
            }

            @Override // com.yygg.note.app.api.dto.proto.v
            public int getTypeValue() {
                return ((d) this.instance).getTypeValue();
            }

            public a setText(String str) {
                copyOnWrite();
                ((d) this.instance).setText(str);
                return this;
            }

            public a setTextBytes(com.google.protobuf.m mVar) {
                copyOnWrite();
                ((d) this.instance).setTextBytes(mVar);
                return this;
            }

            public a setType(b bVar) {
                copyOnWrite();
                ((d) this.instance).setType(bVar);
                return this;
            }

            public a setTypeValue(int i11) {
                copyOnWrite();
                ((d) this.instance).setTypeValue(i11);
                return this;
            }

            private a() {
                super(d.DEFAULT_INSTANCE);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
        public enum b implements com.google.protobuf.s0 {
            WIRE_TEXT_DISPLAY_TYPE_UNKNOWN(0),
            WIRE_TEXT_DISPLAY_TYPE_PLAINTEXT(1),
            WIRE_TEXT_DISPLAY_TYPE_GENERATE_QUIZ(2),
            WIRE_TEXT_DISPLAY_TYPE_GENERATE_PODCAST(3),
            UNRECOGNIZED(-1);

            public static final int WIRE_TEXT_DISPLAY_TYPE_GENERATE_PODCAST_VALUE = 3;
            public static final int WIRE_TEXT_DISPLAY_TYPE_GENERATE_QUIZ_VALUE = 2;
            public static final int WIRE_TEXT_DISPLAY_TYPE_PLAINTEXT_VALUE = 1;
            public static final int WIRE_TEXT_DISPLAY_TYPE_UNKNOWN_VALUE = 0;
            private static final com.google.protobuf.t0 internalValueMap = new a();
            private final int value;

            /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
            public class a implements com.google.protobuf.t0 {
                public b findValueByNumber(int i11) {
                    return b.forNumber(i11);
                }
            }

            /* JADX INFO: renamed from: com.yygg.note.app.api.dto.proto.t$d$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
            public static final class C0117b implements com.google.protobuf.u0 {
                static final com.google.protobuf.u0 INSTANCE = new C0117b();

                private C0117b() {
                }

                @Override // com.google.protobuf.u0
                public boolean isInRange(int i11) {
                    return b.forNumber(i11) != null;
                }
            }

            b(int i11) {
                this.value = i11;
            }

            public static b forNumber(int i11) {
                if (i11 == 0) {
                    return WIRE_TEXT_DISPLAY_TYPE_UNKNOWN;
                }
                if (i11 == 1) {
                    return WIRE_TEXT_DISPLAY_TYPE_PLAINTEXT;
                }
                if (i11 == 2) {
                    return WIRE_TEXT_DISPLAY_TYPE_GENERATE_QUIZ;
                }
                if (i11 != 3) {
                    return null;
                }
                return WIRE_TEXT_DISPLAY_TYPE_GENERATE_PODCAST;
            }

            public static com.google.protobuf.t0 internalGetValueMap() {
                return internalValueMap;
            }

            public static com.google.protobuf.u0 internalGetVerifier() {
                return C0117b.INSTANCE;
            }

            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // com.google.protobuf.s0
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static b valueOf(int i11) {
                return forNumber(i11);
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            com.google.protobuf.l0.registerDefaultInstance(d.class, dVar);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearText() {
            this.text_ = getDefaultInstance().getText();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = 0;
        }

        public static d getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static d parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (d) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static e2 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setText(String str) {
            str.getClass();
            this.text_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTextBytes(com.google.protobuf.m mVar) {
            com.google.protobuf.c.checkByteStringIsUtf8(mVar);
            this.text_ = mVar.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(b bVar) {
            this.type_ = bVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeValue(int i11) {
            this.type_ = i11;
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
                    return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"type_", "text_"});
                case 3:
                    return new d();
                case 4:
                    return new a(0);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    e2 e2Var = PARSER;
                    if (e2Var != null) {
                        return e2Var;
                    }
                    synchronized (d.class) {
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

        @Override // com.yygg.note.app.api.dto.proto.v
        public String getText() {
            return this.text_;
        }

        @Override // com.yygg.note.app.api.dto.proto.v
        public com.google.protobuf.m getTextBytes() {
            return com.google.protobuf.m.g(this.text_);
        }

        @Override // com.yygg.note.app.api.dto.proto.v
        public b getType() {
            b bVarForNumber = b.forNumber(this.type_);
            if (bVarForNumber == null) {
                bVarForNumber = b.UNRECOGNIZED;
            }
            return bVarForNumber;
        }

        @Override // com.yygg.note.app.api.dto.proto.v
        public int getTypeValue() {
            return this.type_;
        }

        public static a newBuilder(d dVar) {
            return (a) DEFAULT_INSTANCE.createBuilder(dVar);
        }

        public static d parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
            return (d) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
        }

        public static d parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
        }

        public static d parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
        }

        public static d parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
        }

        public static d parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static d parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
        }

        public static d parseFrom(InputStream inputStream) throws IOException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
        }

        public static d parseFrom(com.google.protobuf.r rVar) throws IOException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
        }

        public static d parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
            return (d) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
        }
    }

    static {
        t tVar = new t();
        DEFAULT_INSTANCE = tVar;
        com.google.protobuf.l0.registerDefaultInstance(t.class, tVar);
    }

    private t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        if (this.valueCase_ == 3) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFile() {
        if (this.valueCase_ == 2) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMcqAnswer() {
        if (this.valueCase_ == 5) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMcqEvaluation() {
        if (this.valueCase_ == 6) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMcqQuiz() {
        if (this.valueCase_ == 4) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPodcast() {
        if (this.valueCase_ == 7) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearText() {
        if (this.valueCase_ == 1) {
            this.valueCase_ = 0;
            this.value_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.valueCase_ = 0;
        this.value_ = null;
    }

    public static t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAction(com.yygg.note.app.api.dto.proto.b bVar) {
        bVar.getClass();
        if (this.valueCase_ != 3 || this.value_ == com.yygg.note.app.api.dto.proto.b.getDefaultInstance()) {
            this.value_ = bVar;
        } else {
            this.value_ = ((com.yygg.note.app.api.dto.proto.b.a) com.yygg.note.app.api.dto.proto.b.newBuilder((com.yygg.note.app.api.dto.proto.b) this.value_).mergeFrom((com.google.protobuf.l0) bVar)).buildPartial();
        }
        this.valueCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeFile(c cVar) {
        cVar.getClass();
        if (this.valueCase_ != 2 || this.value_ == c.getDefaultInstance()) {
            this.value_ = cVar;
        } else {
            this.value_ = ((c.a) c.newBuilder((c) this.value_).mergeFrom((com.google.protobuf.l0) cVar)).buildPartial();
        }
        this.valueCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMcqAnswer(g gVar) {
        gVar.getClass();
        if (this.valueCase_ != 5 || this.value_ == g.getDefaultInstance()) {
            this.value_ = gVar;
        } else {
            this.value_ = ((g.a) g.newBuilder((g) this.value_).mergeFrom((com.google.protobuf.l0) gVar)).buildPartial();
        }
        this.valueCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMcqEvaluation(j jVar) {
        jVar.getClass();
        if (this.valueCase_ != 6 || this.value_ == j.getDefaultInstance()) {
            this.value_ = jVar;
        } else {
            this.value_ = ((j.a) j.newBuilder((j) this.value_).mergeFrom((com.google.protobuf.l0) jVar)).buildPartial();
        }
        this.valueCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMcqQuiz(e eVar) {
        eVar.getClass();
        if (this.valueCase_ != 4 || this.value_ == e.getDefaultInstance()) {
            this.value_ = eVar;
        } else {
            this.value_ = ((e.a) e.newBuilder((e) this.value_).mergeFrom((com.google.protobuf.l0) eVar)).buildPartial();
        }
        this.valueCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePodcast(n nVar) {
        nVar.getClass();
        if (this.valueCase_ != 7 || this.value_ == n.getDefaultInstance()) {
            this.value_ = nVar;
        } else {
            this.value_ = ((n.a) n.newBuilder((n) this.value_).mergeFrom((com.google.protobuf.l0) nVar)).buildPartial();
        }
        this.valueCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeText(d dVar) {
        dVar.getClass();
        if (this.valueCase_ != 1 || this.value_ == d.getDefaultInstance()) {
            this.value_ = dVar;
        } else {
            this.value_ = ((d.a) d.newBuilder((d) this.value_).mergeFrom((com.google.protobuf.l0) dVar)).buildPartial();
        }
        this.valueCase_ = 1;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static t parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (t) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static t parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static e2 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(com.yygg.note.app.api.dto.proto.b bVar) {
        bVar.getClass();
        this.value_ = bVar;
        this.valueCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFile(c cVar) {
        cVar.getClass();
        this.value_ = cVar;
        this.valueCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMcqAnswer(g gVar) {
        gVar.getClass();
        this.value_ = gVar;
        this.valueCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMcqEvaluation(j jVar) {
        jVar.getClass();
        this.value_ = jVar;
        this.valueCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMcqQuiz(e eVar) {
        eVar.getClass();
        this.value_ = eVar;
        this.valueCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPodcast(n nVar) {
        nVar.getClass();
        this.value_ = nVar;
        this.valueCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(d dVar) {
        dVar.getClass();
        this.value_ = dVar;
        this.valueCase_ = 1;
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
                return com.google.protobuf.l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"value_", "valueCase_", d.class, c.class, com.yygg.note.app.api.dto.proto.b.class, e.class, g.class, j.class, n.class});
            case 3:
                return new t();
            case 4:
                return new a(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (t.class) {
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

    @Override // com.yygg.note.app.api.dto.proto.w
    public com.yygg.note.app.api.dto.proto.b getAction() {
        return this.valueCase_ == 3 ? (com.yygg.note.app.api.dto.proto.b) this.value_ : com.yygg.note.app.api.dto.proto.b.getDefaultInstance();
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public c getFile() {
        return this.valueCase_ == 2 ? (c) this.value_ : c.getDefaultInstance();
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public g getMcqAnswer() {
        return this.valueCase_ == 5 ? (g) this.value_ : g.getDefaultInstance();
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public j getMcqEvaluation() {
        return this.valueCase_ == 6 ? (j) this.value_ : j.getDefaultInstance();
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public e getMcqQuiz() {
        return this.valueCase_ == 4 ? (e) this.value_ : e.getDefaultInstance();
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public n getPodcast() {
        return this.valueCase_ == 7 ? (n) this.value_ : n.getDefaultInstance();
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public d getText() {
        return this.valueCase_ == 1 ? (d) this.value_ : d.getDefaultInstance();
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public b getValueCase() {
        return b.forNumber(this.valueCase_);
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public boolean hasAction() {
        return this.valueCase_ == 3;
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public boolean hasFile() {
        return this.valueCase_ == 2;
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public boolean hasMcqAnswer() {
        return this.valueCase_ == 5;
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public boolean hasMcqEvaluation() {
        return this.valueCase_ == 6;
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public boolean hasMcqQuiz() {
        return this.valueCase_ == 4;
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public boolean hasPodcast() {
        return this.valueCase_ == 7;
    }

    @Override // com.yygg.note.app.api.dto.proto.w
    public boolean hasText() {
        return this.valueCase_ == 1;
    }

    public static a newBuilder(t tVar) {
        return (a) DEFAULT_INSTANCE.createBuilder(tVar);
    }

    public static t parseDelimitedFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (t) com.google.protobuf.l0.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static t parseFrom(ByteBuffer byteBuffer, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, byteBuffer, zVar);
    }

    public static t parseFrom(com.google.protobuf.m mVar) throws InvalidProtocolBufferException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar);
    }

    public static t parseFrom(com.google.protobuf.m mVar, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, mVar, zVar);
    }

    public static t parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static t parseFrom(byte[] bArr, com.google.protobuf.z zVar) throws InvalidProtocolBufferException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, bArr, zVar);
    }

    public static t parseFrom(InputStream inputStream) throws IOException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static t parseFrom(InputStream inputStream, com.google.protobuf.z zVar) throws IOException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, inputStream, zVar);
    }

    public static t parseFrom(com.google.protobuf.r rVar) throws IOException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar);
    }

    public static t parseFrom(com.google.protobuf.r rVar, com.google.protobuf.z zVar) throws IOException {
        return (t) com.google.protobuf.l0.parseFrom(DEFAULT_INSTANCE, rVar, zVar);
    }
}

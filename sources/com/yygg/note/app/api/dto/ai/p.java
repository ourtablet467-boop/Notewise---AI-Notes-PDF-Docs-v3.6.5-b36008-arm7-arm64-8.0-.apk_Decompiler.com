package com.yygg.note.app.api.dto.ai;

import com.yygg.note.app.api.dto.proto.x;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class p {
    static final /* synthetic */ int[] $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiPodcastVoice;
    static final /* synthetic */ int[] $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiUserIntent$WireAiUserIntentType;

    static {
        int[] iArr = new int[x.c.values().length];
        $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiUserIntent$WireAiUserIntentType = iArr;
        try {
            iArr[x.c.WIRE_AI_USER_INTENT_TYPE_GENERATE_PODCAST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiUserIntent$WireAiUserIntentType[x.c.WIRE_AI_USER_INTENT_TYPE_UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiUserIntent$WireAiUserIntentType[x.c.UNRECOGNIZED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[com.yygg.note.app.api.dto.proto.q.values().length];
        $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiPodcastVoice = iArr2;
        try {
            iArr2[com.yygg.note.app.api.dto.proto.q.WIRE_AI_PODCAST_VOICE_UNSPECIFIED.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiPodcastVoice[com.yygg.note.app.api.dto.proto.q.UNRECOGNIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiPodcastVoice[com.yygg.note.app.api.dto.proto.q.WIRE_AI_PODCAST_VOICE_MALE.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$com$yygg$note$app$api$dto$proto$WireProtos$WireAiPodcastVoice[com.yygg.note.app.api.dto.proto.q.WIRE_AI_PODCAST_VOICE_FEMALE.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
    }
}

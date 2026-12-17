package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface f extends x1 {
    int getCorrectAnswerIndex();

    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    String getId();

    com.google.protobuf.m getIdBytes();

    String getOptions(int i11);

    com.google.protobuf.m getOptionsBytes(int i11);

    int getOptionsCount();

    List<String> getOptionsList();

    String getStem();

    com.google.protobuf.m getStemBytes();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}

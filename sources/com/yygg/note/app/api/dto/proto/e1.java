package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface e1 extends x1 {
    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    String getKeywords(int i11);

    com.google.protobuf.m getKeywordsBytes(int i11);

    int getKeywordsCount();

    List<String> getKeywordsList();

    f1 getPack();

    b1 getStickers(int i11);

    int getStickersCount();

    List<b1> getStickersList();

    String getZipUrl();

    com.google.protobuf.m getZipUrlBytes();

    boolean hasPack();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}

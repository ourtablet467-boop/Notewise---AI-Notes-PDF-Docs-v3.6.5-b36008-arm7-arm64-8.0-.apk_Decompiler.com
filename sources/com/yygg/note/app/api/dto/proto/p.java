package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface p extends x1 {
    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    long getDurationMs();

    String getId();

    com.google.protobuf.m getIdBytes();

    String getIntro();

    com.google.protobuf.m getIntroBytes();

    long getIntroStartAtMs();

    String getOutro();

    com.google.protobuf.m getOutroBytes();

    long getOutroStartAtMs();

    n.b getSegment(int i11);

    int getSegmentCount();

    List<n.b> getSegmentList();

    String getTitle();

    com.google.protobuf.m getTitleBytes();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}

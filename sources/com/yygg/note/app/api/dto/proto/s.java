package com.yygg.note.app.api.dto.proto;

import com.google.protobuf.w1;
import com.google.protobuf.x1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface s extends x1 {
    long getCreationTimestamp();

    @Override // com.google.protobuf.x1
    /* synthetic */ w1 getDefaultInstanceForType();

    t getPart(int i11);

    int getPartCount();

    List<t> getPartList();

    r.b getRole();

    int getRoleValue();

    @Override // com.google.protobuf.x1
    /* synthetic */ boolean isInitialized();
}

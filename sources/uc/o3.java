package uc;

import java.util.Collection;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface o3 extends Collection {
    int B(int i11, Object obj);

    int K0(Object obj);

    int add(int i11, Object obj);

    Set entrySet();

    default void forEach(Consumer consumer) {
        consumer.getClass();
        entrySet().forEach(new l3(consumer, 1));
    }

    Set t();

    int z(Object obj);
}

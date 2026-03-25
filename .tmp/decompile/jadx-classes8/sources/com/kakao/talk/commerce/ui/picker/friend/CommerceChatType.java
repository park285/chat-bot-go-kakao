package com.kakao.talk.commerce.ui.picker.friend;

import My0.o;
import Qy0.J;
import com.kakao.talk.commerce.ui.picker.friend.CommerceChatType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CommerceChatType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/friend/CommerceChatType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "OPEN", "NORMAL", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceChatType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CommerceChatType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final CommerceChatType NONE = new CommerceChatType("NONE", 0);
    public static final CommerceChatType OPEN = new CommerceChatType("OPEN", 1);
    public static final CommerceChatType NORMAL = new CommerceChatType("NORMAL", 2);

    /* JADX INFO: compiled from: CommerceChatType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/friend/CommerceChatType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceChatType;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) CommerceChatType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<CommerceChatType> serializer() {
            return a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ CommerceChatType[] $values() {
        return new CommerceChatType[]{NONE, OPEN, NORMAL};
    }

    static {
        CommerceChatType[] commerceChatTypeArr$values = $values();
        $VALUES = commerceChatTypeArr$values;
        $ENTRIES = EnumEntriesKt.a(commerceChatTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: zp.a
            public final Object invoke() {
                return CommerceChatType._init_$_anonymous_();
            }
        });
    }

    private CommerceChatType(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return J.c("com.kakao.talk.commerce.ui.picker.friend.CommerceChatType", values());
    }

    public static EnumEntries<CommerceChatType> getEntries() {
        return $ENTRIES;
    }

    public static CommerceChatType valueOf(String str) {
        return (CommerceChatType) Enum.valueOf(CommerceChatType.class, str);
    }

    public static CommerceChatType[] values() {
        return (CommerceChatType[]) $VALUES.clone();
    }
}

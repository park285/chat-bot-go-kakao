package com.kakao.talk.bubble.plusleverage.model.component;

import My0.n;
import My0.o;
import Qy0.J;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonType;
import java.lang.annotation.Annotation;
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
/* JADX INFO: compiled from: PlusButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "ADDCH", "ADDCH2", "RICH", "AUTO_LANDING", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusButtonType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlusButtonType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @n("addch")
    public static final PlusButtonType ADDCH = new PlusButtonType("ADDCH", 0);

    @n("addch2")
    public static final PlusButtonType ADDCH2 = new PlusButtonType("ADDCH2", 1);

    @n("rich")
    public static final PlusButtonType RICH = new PlusButtonType("RICH", 2);

    @n("auto_landing")
    public static final PlusButtonType AUTO_LANDING = new PlusButtonType("AUTO_LANDING", 3);

    /* JADX INFO: compiled from: PlusButton.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonType;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) PlusButtonType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<PlusButtonType> serializer() {
            return a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ PlusButtonType[] $values() {
        return new PlusButtonType[]{ADDCH, ADDCH2, RICH, AUTO_LANDING};
    }

    static {
        PlusButtonType[] plusButtonTypeArr$values = $values();
        $VALUES = plusButtonTypeArr$values;
        $ENTRIES = EnumEntriesKt.a(plusButtonTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: en.b
            public final Object invoke() {
                return PlusButtonType._init_$_anonymous_();
            }
        });
    }

    private PlusButtonType(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return J.a("com.kakao.talk.bubble.plusleverage.model.component.PlusButtonType", values(), new String[]{"addch", "addch2", "rich", "auto_landing"}, new Annotation[][]{null, null, null, null}, (Annotation[]) null);
    }

    public static EnumEntries<PlusButtonType> getEntries() {
        return $ENTRIES;
    }

    public static PlusButtonType valueOf(String str) {
        return (PlusButtonType) Enum.valueOf(PlusButtonType.class, str);
    }

    public static PlusButtonType[] values() {
        return (PlusButtonType[]) $VALUES.clone();
    }
}

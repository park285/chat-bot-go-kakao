package com.kakao.talk.core.user.data.remote.model;

import My0.n;
import My0.o;
import Qy0.J;
import com.kakao.talk.core.user.data.remote.model.UploadContactsType;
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
/* JADX INFO: compiled from: UploadContactsRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/UploadContactsType;", "", "<init>", "(Ljava/lang/String;I)V", "MANUAL", "PARTIAL", "ALL", "INITIAL", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UploadContactsType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UploadContactsType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @n("MANUAL")
    public static final UploadContactsType MANUAL = new UploadContactsType("MANUAL", 0);

    @n("PARTIAL")
    public static final UploadContactsType PARTIAL = new UploadContactsType("PARTIAL", 1);

    @n("ALL")
    public static final UploadContactsType ALL = new UploadContactsType("ALL", 2);

    @n("INITIAL")
    public static final UploadContactsType INITIAL = new UploadContactsType("INITIAL", 3);

    /* JADX INFO: compiled from: UploadContactsRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/UploadContactsType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsType;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) UploadContactsType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<UploadContactsType> serializer() {
            return a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ UploadContactsType[] $values() {
        return new UploadContactsType[]{MANUAL, PARTIAL, ALL, INITIAL};
    }

    static {
        UploadContactsType[] uploadContactsTypeArr$values = $values();
        $VALUES = uploadContactsTypeArr$values;
        $ENTRIES = EnumEntriesKt.a(uploadContactsTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: Mr.b
            public final Object invoke() {
                return UploadContactsType._init_$_anonymous_();
            }
        });
    }

    private UploadContactsType(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return J.a("com.kakao.talk.core.user.data.remote.model.UploadContactsType", values(), new String[]{"MANUAL", "PARTIAL", "ALL", "INITIAL"}, new Annotation[][]{null, null, null, null}, (Annotation[]) null);
    }

    public static EnumEntries<UploadContactsType> getEntries() {
        return $ENTRIES;
    }

    public static UploadContactsType valueOf(String str) {
        return (UploadContactsType) Enum.valueOf(UploadContactsType.class, str);
    }

    public static UploadContactsType[] values() {
        return (UploadContactsType[]) $VALUES.clone();
    }
}
